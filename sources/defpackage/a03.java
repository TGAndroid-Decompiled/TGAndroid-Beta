package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.ProfilingResult;
import android.util.Log;
import android.view.View;
import j$.util.function.Consumer$CC;
import java.io.File;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.WeakHashMap;
import java.util.function.Consumer;
import org.telegram.messenger.FilesMigrationService;
public final class a03 implements Consumer {
    public final byte a;
    public final Object b;
    public final Object c;

    public a03(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void accept(Object obj) {
        int i;
        n19 n19Var;
        float f;
        float f2;
        float[] fArr;
        byte b = this.a;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((d03) obj3).g((String) obj2, (ProfilingResult) obj);
                return;
            case 1:
                FilesMigrationService filesMigrationService = (FilesMigrationService) obj3;
                Path path = (Path) obj;
                boolean z = FilesMigrationService.c;
                File file = new File((File) obj2, path.getFileName().toString());
                if (Files.isDirectory(path, new LinkOption[0])) {
                    filesMigrationService.c(path.toFile(), file);
                    return;
                }
                try {
                    Files.move(path, file.toPath(), new CopyOption[0]);
                } catch (Exception e) {
                    fd4.g(e, false);
                    try {
                        path.toFile().delete();
                    } catch (Exception e2) {
                        fd4.g(e2, true);
                    }
                }
                filesMigrationService.b++;
                if (System.currentTimeMillis() > 20 || filesMigrationService.b >= filesMigrationService.a - 1) {
                    hm.c3(new om3(filesMigrationService, filesMigrationService.b, (byte) 8));
                    return;
                }
                return;
            case 2:
                i29 i29Var = (i29) obj3;
                n19 n19Var2 = (n19) obj2;
                Canvas canvas = (Canvas) obj;
                sz3 sz3Var = i29Var.y;
                RectF rectF = sz3Var.N;
                WeakHashMap weakHashMap = sz3Var.O;
                Paint paint = sz3Var.c;
                long currentTimeMillis = System.currentTimeMillis() - sz3.g0;
                while (i2 < n19Var2.getChildCount()) {
                    View childAt = n19Var2.getChildAt(i2);
                    if ((childAt instanceof m19) && childAt.getVisibility() == 0) {
                        if (!weakHashMap.containsKey(childAt)) {
                            weakHashMap.put(childAt, Boolean.TRUE);
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setColor(-1);
                            gradientDrawable.setCornerRadius(hm.L(10.0f));
                            f2 = 2.5f;
                            f = 10.0f;
                            childAt.setBackground(new RippleDrawable(ColorStateList.valueOf(788529151), null, new InsetDrawable((Drawable) gradientDrawable, (int) hm.N(2.5f))));
                        } else {
                            f = 10.0f;
                            f2 = 2.5f;
                        }
                        String key = ((m19) childAt).getKey();
                        if (key != null && (fArr = (float[]) sz3Var.n.get(key)) != null) {
                            float b2 = sz3.b(fArr, currentTimeMillis);
                            if (b2 > 0.004f) {
                                float translationX = childAt.getTranslationX() + childAt.getLeft();
                                float translationY = childAt.getTranslationY() + childAt.getTop();
                                i = i2;
                                float N = (int) hm.N(f2);
                                n19Var = n19Var2;
                                rectF.set(translationX + N, translationY + N, (translationX + childAt.getWidth()) - N, (translationY + childAt.getHeight()) - N);
                                if (!childAt.isPressed()) {
                                    paint.setColor(788529151);
                                    paint.setAlpha((int) (46.0f * b2));
                                    canvas.drawRoundRect(rectF, hm.L(f), hm.L(f), paint);
                                }
                                i2 = i + 1;
                                n19Var2 = n19Var;
                            }
                        }
                    }
                    i = i2;
                    n19Var = n19Var2;
                    i2 = i + 1;
                    n19Var2 = n19Var;
                }
                if (!i29Var.d.J.isEmpty()) {
                    i29Var.y.invalidate();
                    return;
                }
                return;
            default:
                String str = (String) obj2;
                l13 l13Var = ((yca) obj3).b;
                k90 k90Var = new k90(new l90(((Integer) obj).intValue()));
                try {
                    l13.g.getClass();
                    l13.g(l13Var.b.b(str, "profiling-manager-info"), j13.a.P(k90Var));
                    return;
                } catch (IOException e3) {
                    Log.w("FirebaseCrashlytics", "Could not persist Profiling Manager info " + str, e3);
                    return;
                }
        }
    }

    public final Consumer andThen(Consumer consumer) {
        byte b = this.a;
        return Consumer$CC.$default$andThen(this, consumer);
    }
}

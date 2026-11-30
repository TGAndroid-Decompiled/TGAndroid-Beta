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
public final class ez2 implements Consumer {
    public final byte a;
    public final Object b;
    public final Object c;

    public ez2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void accept(Object obj) {
        int i;
        f19 f19Var;
        float f;
        float f2;
        float[] fArr;
        byte b = this.a;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((hz2) obj3).g((String) obj2, (ProfilingResult) obj);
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
                    yc4.g(e, false);
                    try {
                        path.toFile().delete();
                    } catch (Exception e2) {
                        yc4.g(e2, true);
                    }
                }
                filesMigrationService.b++;
                if (System.currentTimeMillis() > 20 || filesMigrationService.b >= filesMigrationService.a - 1) {
                    gl.d3(new rl3(filesMigrationService, filesMigrationService.b, (byte) 8));
                    return;
                }
                return;
            case 2:
                z19 z19Var = (z19) obj3;
                f19 f19Var2 = (f19) obj2;
                Canvas canvas = (Canvas) obj;
                wy3 wy3Var = z19Var.y;
                RectF rectF = wy3Var.N;
                WeakHashMap weakHashMap = wy3Var.O;
                Paint paint = wy3Var.c;
                long currentTimeMillis = System.currentTimeMillis() - wy3.g0;
                while (i2 < f19Var2.getChildCount()) {
                    View childAt = f19Var2.getChildAt(i2);
                    if ((childAt instanceof e19) && childAt.getVisibility() == 0) {
                        if (!weakHashMap.containsKey(childAt)) {
                            weakHashMap.put(childAt, Boolean.TRUE);
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setColor(-1);
                            gradientDrawable.setCornerRadius(gl.M(10.0f));
                            f2 = 2.5f;
                            f = 10.0f;
                            childAt.setBackground(new RippleDrawable(ColorStateList.valueOf(788529151), null, new InsetDrawable((Drawable) gradientDrawable, (int) gl.O(2.5f))));
                        } else {
                            f = 10.0f;
                            f2 = 2.5f;
                        }
                        String key = ((e19) childAt).getKey();
                        if (key != null && (fArr = (float[]) wy3Var.n.get(key)) != null) {
                            float b2 = wy3.b(fArr, currentTimeMillis);
                            if (b2 > 0.004f) {
                                float translationX = childAt.getTranslationX() + childAt.getLeft();
                                float translationY = childAt.getTranslationY() + childAt.getTop();
                                i = i2;
                                float O = (int) gl.O(f2);
                                f19Var = f19Var2;
                                rectF.set(translationX + O, translationY + O, (translationX + childAt.getWidth()) - O, (translationY + childAt.getHeight()) - O);
                                if (!childAt.isPressed()) {
                                    paint.setColor(788529151);
                                    paint.setAlpha((int) (46.0f * b2));
                                    canvas.drawRoundRect(rectF, gl.M(f), gl.M(f), paint);
                                }
                                i2 = i + 1;
                                f19Var2 = f19Var;
                            }
                        }
                    }
                    i = i2;
                    f19Var = f19Var2;
                    i2 = i + 1;
                    f19Var2 = f19Var;
                }
                if (!z19Var.d.J.isEmpty()) {
                    z19Var.y.invalidate();
                    return;
                }
                return;
            default:
                String str = (String) obj2;
                p03 p03Var = ((sca) obj3).b;
                k80 k80Var = new k80(new l80(((Integer) obj).intValue()));
                try {
                    p03.g.getClass();
                    p03.g(p03Var.b.b(str, "profiling-manager-info"), n03.a.O(k80Var));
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

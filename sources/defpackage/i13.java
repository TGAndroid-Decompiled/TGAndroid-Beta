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
public final class i13 implements Consumer {
    public final byte a;
    public final Object b;
    public final Object c;

    public i13(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void accept(Object obj) {
        int i;
        z99 z99Var;
        float f;
        float f2;
        float[] fArr;
        byte b = this.a;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((l13) obj3).g((String) obj2, (ProfilingResult) obj);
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
                    zf4.g(e, false);
                    try {
                        path.toFile().delete();
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                    }
                }
                filesMigrationService.b++;
                if (System.currentTimeMillis() > 20 || filesMigrationService.b >= filesMigrationService.a - 1) {
                    bm.g3(new d33(filesMigrationService, filesMigrationService.b, (byte) 9));
                    return;
                }
                return;
            case 2:
                sa9 sa9Var = (sa9) obj3;
                z99 z99Var2 = (z99) obj2;
                Canvas canvas = (Canvas) obj;
                n14 n14Var = sa9Var.y;
                RectF rectF = n14Var.N;
                WeakHashMap weakHashMap = n14Var.O;
                Paint paint = n14Var.c;
                long currentTimeMillis = System.currentTimeMillis() - n14.g0;
                while (i2 < z99Var2.getChildCount()) {
                    View childAt = z99Var2.getChildAt(i2);
                    if ((childAt instanceof y99) && childAt.getVisibility() == 0) {
                        if (!weakHashMap.containsKey(childAt)) {
                            weakHashMap.put(childAt, Boolean.TRUE);
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setColor(-1);
                            gradientDrawable.setCornerRadius(bm.M(10.0f));
                            f2 = 2.5f;
                            f = 10.0f;
                            childAt.setBackground(new RippleDrawable(ColorStateList.valueOf(788529151), null, new InsetDrawable((Drawable) gradientDrawable, (int) bm.O(2.5f))));
                        } else {
                            f = 10.0f;
                            f2 = 2.5f;
                        }
                        String key = ((y99) childAt).getKey();
                        if (key != null && (fArr = (float[]) n14Var.n.get(key)) != null) {
                            float b2 = n14.b(fArr, currentTimeMillis);
                            if (b2 > 0.004f) {
                                float translationX = childAt.getTranslationX() + childAt.getLeft();
                                float translationY = childAt.getTranslationY() + childAt.getTop();
                                i = i2;
                                float O = (int) bm.O(f2);
                                z99Var = z99Var2;
                                rectF.set(translationX + O, translationY + O, (translationX + childAt.getWidth()) - O, (translationY + childAt.getHeight()) - O);
                                if (!childAt.isPressed()) {
                                    paint.setColor(788529151);
                                    paint.setAlpha((int) (46.0f * b2));
                                    canvas.drawRoundRect(rectF, bm.M(f), bm.M(f), paint);
                                }
                                i2 = i + 1;
                                z99Var2 = z99Var;
                            }
                        }
                    }
                    i = i2;
                    z99Var = z99Var2;
                    i2 = i + 1;
                    z99Var2 = z99Var;
                }
                if (!sa9Var.d.J.isEmpty()) {
                    sa9Var.y.invalidate();
                    return;
                }
                return;
            default:
                String str = (String) obj2;
                u23 u23Var = ((lla) obj3).b;
                t90 t90Var = new t90(new u90(((Integer) obj).intValue()));
                try {
                    u23.g.getClass();
                    u23.g(u23Var.b.b(str, "profiling-manager-info"), s23.a.t(t90Var));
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

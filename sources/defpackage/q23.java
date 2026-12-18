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
public final class q23 implements Consumer {
    public final byte a;
    public final Object b;
    public final Object c;

    public q23(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void accept(Object obj) {
        int i;
        ye9 ye9Var;
        float f;
        float f2;
        float[] fArr;
        byte b = this.a;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((t23) obj3).g((String) obj2, (ProfilingResult) obj);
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
                    pj4.g(e, false);
                    try {
                        path.toFile().delete();
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                    }
                }
                filesMigrationService.b++;
                if (System.currentTimeMillis() > 20 || filesMigrationService.b >= filesMigrationService.a - 1) {
                    cm.f3(new k43(filesMigrationService, filesMigrationService.b, (byte) 10));
                    return;
                }
                return;
            case 2:
                tf9 tf9Var = (tf9) obj3;
                ye9 ye9Var2 = (ye9) obj2;
                Canvas canvas = (Canvas) obj;
                j44 j44Var = tf9Var.y;
                RectF rectF = j44Var.Q;
                WeakHashMap weakHashMap = j44Var.R;
                Paint paint = j44Var.c;
                long currentTimeMillis = System.currentTimeMillis() - j44.j0;
                while (i2 < ye9Var2.getChildCount()) {
                    View childAt = ye9Var2.getChildAt(i2);
                    if ((childAt instanceof xe9) && childAt.getVisibility() == 0) {
                        if (!weakHashMap.containsKey(childAt)) {
                            weakHashMap.put(childAt, Boolean.TRUE);
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setColor(-1);
                            gradientDrawable.setCornerRadius(cm.M(10.0f));
                            f2 = 2.5f;
                            f = 10.0f;
                            childAt.setBackground(new RippleDrawable(ColorStateList.valueOf(788529151), null, new InsetDrawable((Drawable) gradientDrawable, (int) cm.O(2.5f))));
                        } else {
                            f = 10.0f;
                            f2 = 2.5f;
                        }
                        String key = ((xe9) childAt).getKey();
                        if (key != null && (fArr = (float[]) j44Var.n.get(key)) != null) {
                            float b2 = j44.b(currentTimeMillis, fArr);
                            if (b2 > 0.004f) {
                                float translationX = childAt.getTranslationX() + childAt.getLeft();
                                float translationY = childAt.getTranslationY() + childAt.getTop();
                                i = i2;
                                float O = (int) cm.O(f2);
                                ye9Var = ye9Var2;
                                rectF.set(translationX + O, translationY + O, (translationX + childAt.getWidth()) - O, (translationY + childAt.getHeight()) - O);
                                if (!childAt.isPressed()) {
                                    paint.setColor(788529151);
                                    paint.setAlpha((int) (46.0f * b2));
                                    canvas.drawRoundRect(rectF, cm.M(f), cm.M(f), paint);
                                }
                                i2 = i + 1;
                                ye9Var2 = ye9Var;
                            }
                        }
                    }
                    i = i2;
                    ye9Var = ye9Var2;
                    i2 = i + 1;
                    ye9Var2 = ye9Var;
                }
                if (!tf9Var.d.M.isEmpty()) {
                    tf9Var.y.invalidate();
                    return;
                }
                return;
            default:
                String str = (String) obj2;
                b43 b43Var = ((kra) obj3).b;
                ea0 ea0Var = new ea0(new fa0(((Integer) obj).intValue()));
                try {
                    b43.g.getClass();
                    b43.g(b43Var.b.b(str, "profiling-manager-info"), z33.a.B0(ea0Var));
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

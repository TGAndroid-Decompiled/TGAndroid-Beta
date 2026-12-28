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
public final class p03 implements Consumer {
    public final byte a;
    public final Object b;
    public final Object c;

    public p03(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void accept(Object obj) {
        int i;
        n79 n79Var;
        float f;
        float f2;
        float[] fArr;
        byte b = this.a;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((s03) obj3).g((String) obj2, (ProfilingResult) obj);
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
                    tg4.g(e, false);
                    try {
                        path.toFile().delete();
                    } catch (Exception e2) {
                        tg4.g(e2, true);
                    }
                }
                filesMigrationService.b++;
                if (System.currentTimeMillis() > 20 || filesMigrationService.b >= filesMigrationService.a - 1) {
                    nm.h3(new k23(filesMigrationService, filesMigrationService.b, (byte) 9));
                    return;
                }
                return;
            case 2:
                i89 i89Var = (i89) obj3;
                n79 n79Var2 = (n79) obj2;
                Canvas canvas = (Canvas) obj;
                g24 g24Var = i89Var.y;
                RectF rectF = g24Var.Q;
                WeakHashMap weakHashMap = g24Var.R;
                Paint paint = g24Var.c;
                long currentTimeMillis = System.currentTimeMillis() - g24.j0;
                while (i2 < n79Var2.getChildCount()) {
                    View childAt = n79Var2.getChildAt(i2);
                    if ((childAt instanceof m79) && childAt.getVisibility() == 0) {
                        if (!weakHashMap.containsKey(childAt)) {
                            weakHashMap.put(childAt, Boolean.TRUE);
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setColor(-1);
                            gradientDrawable.setCornerRadius(nm.M(10.0f));
                            f2 = 2.5f;
                            f = 10.0f;
                            childAt.setBackground(new RippleDrawable(ColorStateList.valueOf(788529151), null, new InsetDrawable((Drawable) gradientDrawable, (int) nm.O(2.5f))));
                        } else {
                            f = 10.0f;
                            f2 = 2.5f;
                        }
                        String key = ((m79) childAt).getKey();
                        if (key != null && (fArr = (float[]) g24Var.n.get(key)) != null) {
                            float b2 = g24.b(currentTimeMillis, fArr);
                            if (b2 > 0.004f) {
                                float translationX = childAt.getTranslationX() + childAt.getLeft();
                                float translationY = childAt.getTranslationY() + childAt.getTop();
                                i = i2;
                                float O = (int) nm.O(f2);
                                n79Var = n79Var2;
                                rectF.set(translationX + O, translationY + O, (translationX + childAt.getWidth()) - O, (translationY + childAt.getHeight()) - O);
                                if (!childAt.isPressed()) {
                                    paint.setColor(788529151);
                                    paint.setAlpha((int) (46.0f * b2));
                                    canvas.drawRoundRect(rectF, nm.M(f), nm.M(f), paint);
                                }
                                i2 = i + 1;
                                n79Var2 = n79Var;
                            }
                        }
                    }
                    i = i2;
                    n79Var = n79Var2;
                    i2 = i + 1;
                    n79Var2 = n79Var;
                }
                if (!i89Var.d.M.isEmpty()) {
                    i89Var.y.invalidate();
                    return;
                }
                return;
            default:
                String str = (String) obj2;
                b23 b23Var = ((lia) obj3).b;
                ma0 ma0Var = new ma0(new na0(((Integer) obj).intValue()));
                try {
                    b23.g.getClass();
                    b23.g(b23Var.b.b(str, "profiling-manager-info"), z13.a.t0(ma0Var));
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

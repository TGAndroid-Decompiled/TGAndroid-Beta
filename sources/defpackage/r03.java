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
public final class r03 implements Consumer {
    public final byte a;
    public final Object b;
    public final Object c;

    public r03(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void accept(Object obj) {
        int i;
        h99 h99Var;
        float f;
        float f2;
        float[] fArr;
        byte b = this.a;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((u03) obj3).g((String) obj2, (ProfilingResult) obj);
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
                    ug4.g(e, false);
                    try {
                        path.toFile().delete();
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                    }
                }
                filesMigrationService.b++;
                if (System.currentTimeMillis() > 20 || filesMigrationService.b >= filesMigrationService.a - 1) {
                    nm.h3(new l23(filesMigrationService, filesMigrationService.b, (byte) 9));
                    return;
                }
                return;
            case 2:
                ba9 ba9Var = (ba9) obj3;
                h99 h99Var2 = (h99) obj2;
                Canvas canvas = (Canvas) obj;
                h24 h24Var = ba9Var.y;
                RectF rectF = h24Var.Q;
                WeakHashMap weakHashMap = h24Var.R;
                Paint paint = h24Var.c;
                long currentTimeMillis = System.currentTimeMillis() - h24.j0;
                while (i2 < h99Var2.getChildCount()) {
                    View childAt = h99Var2.getChildAt(i2);
                    if ((childAt instanceof g99) && childAt.getVisibility() == 0) {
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
                        String key = ((g99) childAt).getKey();
                        if (key != null && (fArr = (float[]) h24Var.n.get(key)) != null) {
                            float b2 = h24.b(currentTimeMillis, fArr);
                            if (b2 > 0.004f) {
                                float translationX = childAt.getTranslationX() + childAt.getLeft();
                                float translationY = childAt.getTranslationY() + childAt.getTop();
                                i = i2;
                                float O = (int) nm.O(f2);
                                h99Var = h99Var2;
                                rectF.set(translationX + O, translationY + O, (translationX + childAt.getWidth()) - O, (translationY + childAt.getHeight()) - O);
                                if (!childAt.isPressed()) {
                                    paint.setColor(788529151);
                                    paint.setAlpha((int) (46.0f * b2));
                                    canvas.drawRoundRect(rectF, nm.M(f), nm.M(f), paint);
                                }
                                i2 = i + 1;
                                h99Var2 = h99Var;
                            }
                        }
                    }
                    i = i2;
                    h99Var = h99Var2;
                    i2 = i + 1;
                    h99Var2 = h99Var;
                }
                if (!ba9Var.d.M.isEmpty()) {
                    ba9Var.y.invalidate();
                    return;
                }
                return;
            default:
                String str = (String) obj2;
                c23 c23Var = ((fka) obj3).b;
                ma0 ma0Var = new ma0(new na0(((Integer) obj).intValue()));
                try {
                    c23.g.getClass();
                    c23.g(c23Var.b.b(str, "profiling-manager-info"), a23.a.r0(ma0Var));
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

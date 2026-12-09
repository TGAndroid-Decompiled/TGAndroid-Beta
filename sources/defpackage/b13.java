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
public final class b13 implements Consumer {
    public final byte a;
    public final Object b;
    public final Object c;

    public b13(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void accept(Object obj) {
        int i;
        h79 h79Var;
        float f;
        float f2;
        float[] fArr;
        byte b = this.a;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((e13) obj3).g((String) obj2, (ProfilingResult) obj);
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
                    mf4.g(e, false);
                    try {
                        path.toFile().delete();
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                    }
                }
                filesMigrationService.b++;
                if (System.currentTimeMillis() > 20 || filesMigrationService.b >= filesMigrationService.a - 1) {
                    bm.f3(new v23(filesMigrationService, filesMigrationService.b, (byte) 10));
                    return;
                }
                return;
            case 2:
                a89 a89Var = (a89) obj3;
                h79 h79Var2 = (h79) obj2;
                Canvas canvas = (Canvas) obj;
                a14 a14Var = a89Var.y;
                RectF rectF = a14Var.N;
                WeakHashMap weakHashMap = a14Var.O;
                Paint paint = a14Var.c;
                long currentTimeMillis = System.currentTimeMillis() - a14.g0;
                while (i2 < h79Var2.getChildCount()) {
                    View childAt = h79Var2.getChildAt(i2);
                    if ((childAt instanceof g79) && childAt.getVisibility() == 0) {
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
                        String key = ((g79) childAt).getKey();
                        if (key != null && (fArr = (float[]) a14Var.n.get(key)) != null) {
                            float b2 = a14.b(fArr, currentTimeMillis);
                            if (b2 > 0.004f) {
                                float translationX = childAt.getTranslationX() + childAt.getLeft();
                                float translationY = childAt.getTranslationY() + childAt.getTop();
                                i = i2;
                                float O = (int) bm.O(f2);
                                h79Var = h79Var2;
                                rectF.set(translationX + O, translationY + O, (translationX + childAt.getWidth()) - O, (translationY + childAt.getHeight()) - O);
                                if (!childAt.isPressed()) {
                                    paint.setColor(788529151);
                                    paint.setAlpha((int) (46.0f * b2));
                                    canvas.drawRoundRect(rectF, bm.M(f), bm.M(f), paint);
                                }
                                i2 = i + 1;
                                h79Var2 = h79Var;
                            }
                        }
                    }
                    i = i2;
                    h79Var = h79Var2;
                    i2 = i + 1;
                    h79Var2 = h79Var;
                }
                if (!a89Var.d.J.isEmpty()) {
                    a89Var.y.invalidate();
                    return;
                }
                return;
            default:
                String str = (String) obj2;
                m23 m23Var = ((fia) obj3).b;
                s90 s90Var = new s90(new t90(((Integer) obj).intValue()));
                try {
                    m23.g.getClass();
                    m23.g(m23Var.b.b(str, "profiling-manager-info"), k23.a.v(s90Var));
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

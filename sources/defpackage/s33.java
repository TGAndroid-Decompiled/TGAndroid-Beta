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
public final class s33 implements Consumer {
    public final byte a;
    public final Object b;
    public final Object c;

    public s33(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void accept(Object obj) {
        int i;
        sg9 sg9Var;
        float f;
        float f2;
        float[] fArr;
        byte b = this.a;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((v33) obj3).g((String) obj2, (ProfilingResult) obj);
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
                    tk4.g(e, false);
                    try {
                        path.toFile().delete();
                    } catch (Exception e2) {
                        tk4.g(e2, true);
                    }
                }
                filesMigrationService.b++;
                if (System.currentTimeMillis() > 20 || filesMigrationService.b >= filesMigrationService.a - 1) {
                    cn.g3(new n53(filesMigrationService, filesMigrationService.b, (byte) 9));
                    return;
                }
                return;
            case 2:
                mh9 mh9Var = (mh9) obj3;
                sg9 sg9Var2 = (sg9) obj2;
                Canvas canvas = (Canvas) obj;
                q54 q54Var = mh9Var.y;
                RectF rectF = q54Var.Q;
                WeakHashMap weakHashMap = q54Var.R;
                Paint paint = q54Var.c;
                long currentTimeMillis = System.currentTimeMillis() - q54.j0;
                while (i2 < sg9Var2.getChildCount()) {
                    View childAt = sg9Var2.getChildAt(i2);
                    if ((childAt instanceof rg9) && childAt.getVisibility() == 0) {
                        if (!weakHashMap.containsKey(childAt)) {
                            weakHashMap.put(childAt, Boolean.TRUE);
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setColor(-1);
                            gradientDrawable.setCornerRadius(cn.M(10.0f));
                            f2 = 2.5f;
                            f = 10.0f;
                            childAt.setBackground(new RippleDrawable(ColorStateList.valueOf(788529151), null, new InsetDrawable((Drawable) gradientDrawable, (int) cn.O(2.5f))));
                        } else {
                            f = 10.0f;
                            f2 = 2.5f;
                        }
                        String key = ((rg9) childAt).getKey();
                        if (key != null && (fArr = (float[]) q54Var.n.get(key)) != null) {
                            float b2 = q54.b(currentTimeMillis, fArr);
                            if (b2 > 0.004f) {
                                float translationX = childAt.getTranslationX() + childAt.getLeft();
                                float translationY = childAt.getTranslationY() + childAt.getTop();
                                i = i2;
                                float O = (int) cn.O(f2);
                                sg9Var = sg9Var2;
                                rectF.set(translationX + O, translationY + O, (translationX + childAt.getWidth()) - O, (translationY + childAt.getHeight()) - O);
                                if (!childAt.isPressed()) {
                                    paint.setColor(788529151);
                                    paint.setAlpha((int) (46.0f * b2));
                                    canvas.drawRoundRect(rectF, cn.M(f), cn.M(f), paint);
                                }
                                i2 = i + 1;
                                sg9Var2 = sg9Var;
                            }
                        }
                    }
                    i = i2;
                    sg9Var = sg9Var2;
                    i2 = i + 1;
                    sg9Var2 = sg9Var;
                }
                if (!mh9Var.d.M.isEmpty()) {
                    mh9Var.y.invalidate();
                    return;
                }
                return;
            default:
                String str = (String) obj2;
                e53 e53Var = ((bta) obj3).b;
                eb0 eb0Var = new eb0(new fb0(((Integer) obj).intValue()));
                try {
                    e53.g.getClass();
                    e53.g(e53Var.b.b(str, "profiling-manager-info"), c53.a.H0(eb0Var));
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

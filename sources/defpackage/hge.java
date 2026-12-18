package defpackage;

import android.graphics.Path;
import android.graphics.RectF;
public abstract class hge {
    public static RectF a;

    public static void a(Path path, RectF rectF, float f) {
        if (path == null) {
            return;
        }
        if (a == null) {
            a = new RectF();
        }
        float f2 = 2.0f * f;
        path.rewind();
        a.set(0.0f, -rectF.height(), f2, (-rectF.height()) + f2);
        path.arcTo(a, 180.0f, 90.0f);
        a.set(rectF.width() - f2, -rectF.height(), rectF.width(), (-rectF.height()) + f2);
        path.arcTo(a, 270.0f, 90.0f);
        a.set(rectF.width() - f2, -f2, rectF.width(), 0.0f);
        path.arcTo(a, 0.0f, 90.0f);
        path.quadTo(f, 0.0f, f, 0.0f);
        path.cubicTo(cm.M(7.62f), cm.M(-0.5f), cm.M(5.807f), cm.M(-1.502f), cm.M(6.02f), cm.M(-1.386f));
        path.cubicTo(cm.M(4.814f), cm.M(-0.81f), cm.M(2.706f), cm.M(-0.133f), cm.M(3.6f), cm.M(-0.44f));
        path.cubicTo(cm.M(1.004f), cm.M(-0.206f), cm.M(-0.047f), cm.M(-0.32f), cm.M(0.247f), cm.M(-0.29f));
        path.cubicTo(cm.M(-0.334f), cm.M(-1.571f), 0.0f, cm.M(-1.155f), cm.M(-0.06f), cm.M(-1.154f));
        path.cubicTo(cm.M(1.083f), cm.M(-2.123f), cm.M(1.667f), cm.M(-3.667f), cm.M(1.453f), cm.M(-3.12f));
        path.cubicTo(cm.M(2.1f), cm.M(-4.793f), cm.M(1.24f), cm.M(-6.267f), cm.M(1.67f), cm.M(-5.53f));
        float f3 = -f;
        path.quadTo(0.0f, cm.M(2.187f) + f3, 0.0f, f3);
        path.close();
        path.offset(rectF.left, rectF.bottom);
    }
}

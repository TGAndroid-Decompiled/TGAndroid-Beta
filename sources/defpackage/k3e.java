package defpackage;

import android.graphics.Path;
import android.graphics.RectF;
public abstract class k3e {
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
        path.cubicTo(am.M(7.62f), am.M(-0.5f), am.M(5.807f), am.M(-1.502f), am.M(6.02f), am.M(-1.386f));
        path.cubicTo(am.M(4.814f), am.M(-0.81f), am.M(2.706f), am.M(-0.133f), am.M(3.6f), am.M(-0.44f));
        path.cubicTo(am.M(1.004f), am.M(-0.206f), am.M(-0.047f), am.M(-0.32f), am.M(0.247f), am.M(-0.29f));
        path.cubicTo(am.M(-0.334f), am.M(-1.571f), 0.0f, am.M(-1.155f), am.M(-0.06f), am.M(-1.154f));
        path.cubicTo(am.M(1.083f), am.M(-2.123f), am.M(1.667f), am.M(-3.667f), am.M(1.453f), am.M(-3.12f));
        path.cubicTo(am.M(2.1f), am.M(-4.793f), am.M(1.24f), am.M(-6.267f), am.M(1.67f), am.M(-5.53f));
        float f3 = -f;
        path.quadTo(0.0f, am.M(2.187f) + f3, 0.0f, f3);
        path.close();
        path.offset(rectF.left, rectF.bottom);
    }
}

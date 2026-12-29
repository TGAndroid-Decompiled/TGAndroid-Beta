package defpackage;

import android.graphics.Path;
import android.graphics.RectF;
public abstract class qwg {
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
        path.cubicTo(nm.M(7.62f), nm.M(-0.5f), nm.M(5.807f), nm.M(-1.502f), nm.M(6.02f), nm.M(-1.386f));
        path.cubicTo(nm.M(4.814f), nm.M(-0.81f), nm.M(2.706f), nm.M(-0.133f), nm.M(3.6f), nm.M(-0.44f));
        path.cubicTo(nm.M(1.004f), nm.M(-0.206f), nm.M(-0.047f), nm.M(-0.32f), nm.M(0.247f), nm.M(-0.29f));
        path.cubicTo(nm.M(-0.334f), nm.M(-1.571f), 0.0f, nm.M(-1.155f), nm.M(-0.06f), nm.M(-1.154f));
        path.cubicTo(nm.M(1.083f), nm.M(-2.123f), nm.M(1.667f), nm.M(-3.667f), nm.M(1.453f), nm.M(-3.12f));
        path.cubicTo(nm.M(2.1f), nm.M(-4.793f), nm.M(1.24f), nm.M(-6.267f), nm.M(1.67f), nm.M(-5.53f));
        float f3 = -f;
        path.quadTo(0.0f, nm.M(2.187f) + f3, 0.0f, f3);
        path.close();
        path.offset(rectF.left, rectF.bottom);
    }
}

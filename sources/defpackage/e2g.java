package defpackage;

import android.graphics.Path;
import android.graphics.RectF;
public abstract class e2g {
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
        path.cubicTo(an.M(7.62f), an.M(-0.5f), an.M(5.807f), an.M(-1.502f), an.M(6.02f), an.M(-1.386f));
        path.cubicTo(an.M(4.814f), an.M(-0.81f), an.M(2.706f), an.M(-0.133f), an.M(3.6f), an.M(-0.44f));
        path.cubicTo(an.M(1.004f), an.M(-0.206f), an.M(-0.047f), an.M(-0.32f), an.M(0.247f), an.M(-0.29f));
        path.cubicTo(an.M(-0.334f), an.M(-1.571f), 0.0f, an.M(-1.155f), an.M(-0.06f), an.M(-1.154f));
        path.cubicTo(an.M(1.083f), an.M(-2.123f), an.M(1.667f), an.M(-3.667f), an.M(1.453f), an.M(-3.12f));
        path.cubicTo(an.M(2.1f), an.M(-4.793f), an.M(1.24f), an.M(-6.267f), an.M(1.67f), an.M(-5.53f));
        float f3 = -f;
        path.quadTo(0.0f, an.M(2.187f) + f3, 0.0f, f3);
        path.close();
        path.offset(rectF.left, rectF.bottom);
    }
}

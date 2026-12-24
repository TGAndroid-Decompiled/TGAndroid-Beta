package defpackage;

import android.graphics.Path;
import android.graphics.RectF;
public abstract class l8e {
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
        path.cubicTo(bm.M(7.62f), bm.M(-0.5f), bm.M(5.807f), bm.M(-1.502f), bm.M(6.02f), bm.M(-1.386f));
        path.cubicTo(bm.M(4.814f), bm.M(-0.81f), bm.M(2.706f), bm.M(-0.133f), bm.M(3.6f), bm.M(-0.44f));
        path.cubicTo(bm.M(1.004f), bm.M(-0.206f), bm.M(-0.047f), bm.M(-0.32f), bm.M(0.247f), bm.M(-0.29f));
        path.cubicTo(bm.M(-0.334f), bm.M(-1.571f), 0.0f, bm.M(-1.155f), bm.M(-0.06f), bm.M(-1.154f));
        path.cubicTo(bm.M(1.083f), bm.M(-2.123f), bm.M(1.667f), bm.M(-3.667f), bm.M(1.453f), bm.M(-3.12f));
        path.cubicTo(bm.M(2.1f), bm.M(-4.793f), bm.M(1.24f), bm.M(-6.267f), bm.M(1.67f), bm.M(-5.53f));
        float f3 = -f;
        path.quadTo(0.0f, bm.M(2.187f) + f3, 0.0f, f3);
        path.close();
        path.offset(rectF.left, rectF.bottom);
    }
}

package defpackage;

import android.graphics.Path;
import android.graphics.RectF;
public abstract class d1e {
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
        path.cubicTo(pl.M(7.62f), pl.M(-0.5f), pl.M(5.807f), pl.M(-1.502f), pl.M(6.02f), pl.M(-1.386f));
        path.cubicTo(pl.M(4.814f), pl.M(-0.81f), pl.M(2.706f), pl.M(-0.133f), pl.M(3.6f), pl.M(-0.44f));
        path.cubicTo(pl.M(1.004f), pl.M(-0.206f), pl.M(-0.047f), pl.M(-0.32f), pl.M(0.247f), pl.M(-0.29f));
        path.cubicTo(pl.M(-0.334f), pl.M(-1.571f), 0.0f, pl.M(-1.155f), pl.M(-0.06f), pl.M(-1.154f));
        path.cubicTo(pl.M(1.083f), pl.M(-2.123f), pl.M(1.667f), pl.M(-3.667f), pl.M(1.453f), pl.M(-3.12f));
        path.cubicTo(pl.M(2.1f), pl.M(-4.793f), pl.M(1.24f), pl.M(-6.267f), pl.M(1.67f), pl.M(-5.53f));
        float f3 = -f;
        path.quadTo(0.0f, pl.M(2.187f) + f3, 0.0f, f3);
        path.close();
        path.offset(rectF.left, rectF.bottom);
    }
}

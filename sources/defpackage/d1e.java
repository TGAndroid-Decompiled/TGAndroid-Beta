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
        path.cubicTo(ol.M(7.62f), ol.M(-0.5f), ol.M(5.807f), ol.M(-1.502f), ol.M(6.02f), ol.M(-1.386f));
        path.cubicTo(ol.M(4.814f), ol.M(-0.81f), ol.M(2.706f), ol.M(-0.133f), ol.M(3.6f), ol.M(-0.44f));
        path.cubicTo(ol.M(1.004f), ol.M(-0.206f), ol.M(-0.047f), ol.M(-0.32f), ol.M(0.247f), ol.M(-0.29f));
        path.cubicTo(ol.M(-0.334f), ol.M(-1.571f), 0.0f, ol.M(-1.155f), ol.M(-0.06f), ol.M(-1.154f));
        path.cubicTo(ol.M(1.083f), ol.M(-2.123f), ol.M(1.667f), ol.M(-3.667f), ol.M(1.453f), ol.M(-3.12f));
        path.cubicTo(ol.M(2.1f), ol.M(-4.793f), ol.M(1.24f), ol.M(-6.267f), ol.M(1.67f), ol.M(-5.53f));
        float f3 = -f;
        path.quadTo(0.0f, ol.M(2.187f) + f3, 0.0f, f3);
        path.close();
        path.offset(rectF.left, rectF.bottom);
    }
}

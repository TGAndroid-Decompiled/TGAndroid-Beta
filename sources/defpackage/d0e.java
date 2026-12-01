package defpackage;

import android.graphics.Path;
import android.graphics.RectF;
public abstract class d0e {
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
        path.cubicTo(gl.M(7.62f), gl.M(-0.5f), gl.M(5.807f), gl.M(-1.502f), gl.M(6.02f), gl.M(-1.386f));
        path.cubicTo(gl.M(4.814f), gl.M(-0.81f), gl.M(2.706f), gl.M(-0.133f), gl.M(3.6f), gl.M(-0.44f));
        path.cubicTo(gl.M(1.004f), gl.M(-0.206f), gl.M(-0.047f), gl.M(-0.32f), gl.M(0.247f), gl.M(-0.29f));
        path.cubicTo(gl.M(-0.334f), gl.M(-1.571f), 0.0f, gl.M(-1.155f), gl.M(-0.06f), gl.M(-1.154f));
        path.cubicTo(gl.M(1.083f), gl.M(-2.123f), gl.M(1.667f), gl.M(-3.667f), gl.M(1.453f), gl.M(-3.12f));
        path.cubicTo(gl.M(2.1f), gl.M(-4.793f), gl.M(1.24f), gl.M(-6.267f), gl.M(1.67f), gl.M(-5.53f));
        float f3 = -f;
        path.quadTo(0.0f, gl.M(2.187f) + f3, 0.0f, f3);
        path.close();
        path.offset(rectF.left, rectF.bottom);
    }
}

package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public abstract class gz3 {
    public byte a;
    public float b;
    public float c;
    public float d = 0.0f;
    public int e = 0;
    public final RectF f = new RectF();
    public final e61 g;
    public final gn h;

    public gz3(kz3 kz3Var) {
        this.g = new e61(kz3Var);
        this.h = new gn(350L, kz3Var, t63.h);
    }

    public abstract void a(Canvas canvas, float f, float f2);

    public void b(boolean z) {
    }
}

package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public abstract class cy3 {
    public byte a;
    public float b;
    public float c;
    public float d = 0.0f;
    public int e = 0;
    public final RectF f = new RectF();
    public final h51 g;
    public final lm h;

    public cy3(gy3 gy3Var) {
        this.g = new h51(gy3Var);
        this.h = new lm(350L, gy3Var, q53.h);
    }

    public abstract void a(Canvas canvas, float f, float f2);

    public void b(boolean z) {
    }
}

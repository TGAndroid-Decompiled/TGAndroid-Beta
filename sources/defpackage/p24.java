package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public abstract class p24 {
    public byte a;
    public float b;
    public float c;
    public float d = 0.0f;
    public int e = 0;
    public final RectF f = new RectF();
    public final v61 g;
    public final hn h;

    public p24(t24 t24Var) {
        this.g = new v61(t24Var);
        this.h = new hn(350L, t24Var, i83.h);
    }

    public abstract void a(Canvas canvas, float f, float f2);

    public void b(boolean z) {
    }
}

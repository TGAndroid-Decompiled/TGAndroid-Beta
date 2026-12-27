package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public abstract class s34 {
    public byte a;
    public float b;
    public float c;
    public float d = 0.0f;
    public int e = 0;
    public final RectF f = new RectF();
    public final p71 g;
    public final go h;

    public s34(w34 w34Var) {
        this.g = new p71(w34Var);
        this.h = new go(350L, w34Var, d93.h);
    }

    public abstract void a(Canvas canvas, float f, float f2);

    public void b(boolean z) {
    }
}

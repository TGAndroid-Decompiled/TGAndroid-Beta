package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public abstract class ez3 {
    public byte a;
    public float b;
    public float c;
    public float d = 0.0f;
    public int e = 0;
    public final RectF f = new RectF();
    public final e61 g;
    public final fn h;

    public ez3(iz3 iz3Var) {
        this.g = new e61(iz3Var);
        this.h = new fn(350L, iz3Var, r63.h);
    }

    public abstract void a(Canvas canvas, float f, float f2);

    public void b(boolean z) {
    }
}

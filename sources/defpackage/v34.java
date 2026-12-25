package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public abstract class v34 {
    public byte a;
    public float b;
    public float c;
    public float d = 0.0f;
    public int e = 0;
    public final RectF f = new RectF();
    public final t71 g;
    public final io h;

    public v34(z34 z34Var) {
        this.g = new t71(z34Var);
        this.h = new io(350L, z34Var, k93.h);
    }

    public abstract void a(Canvas canvas, float f, float f2);

    public void b(boolean z) {
    }
}

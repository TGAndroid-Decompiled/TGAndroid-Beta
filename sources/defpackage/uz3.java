package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public abstract class uz3 {
    public byte a;
    public float b;
    public float c;
    public float d = 0.0f;
    public int e = 0;
    public final RectF f = new RectF();
    public final e61 g;
    public final gn h;

    public uz3(yz3 yz3Var) {
        this.g = new e61(yz3Var);
        this.h = new gn(350L, yz3Var, f73.h);
    }

    public abstract void a(Canvas canvas, float f, float f2);

    public void b(boolean z) {
    }
}

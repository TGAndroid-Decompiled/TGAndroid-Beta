package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public abstract class cz3 {
    public byte a;
    public float b;
    public float c;
    public float d = 0.0f;
    public int e = 0;
    public final RectF f = new RectF();
    public final z51 g;
    public final zm h;

    public cz3(gz3 gz3Var) {
        this.g = new z51(gz3Var);
        this.h = new zm(350L, gz3Var, n63.h);
    }

    public abstract void a(Canvas canvas, float f, float f2);

    public void b(boolean z) {
    }
}

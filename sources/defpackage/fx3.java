package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public abstract class fx3 {
    public byte a;
    public float b;
    public float c;
    public float d = 0.0f;
    public int e = 0;
    public final RectF f = new RectF();
    public final w41 g;
    public final mm h;

    public fx3(jx3 jx3Var) {
        this.g = new w41(jx3Var);
        this.h = new mm(350L, jx3Var, v43.h);
    }

    public abstract void a(Canvas canvas, float f, float f2);

    public void b(boolean z) {
    }
}

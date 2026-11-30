package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public abstract class cx3 {
    public byte a;
    public float b;
    public float c;
    public float d = 0.0f;
    public int e = 0;
    public final RectF f = new RectF();
    public final w41 g;
    public final lm h;

    public cx3(gx3 gx3Var) {
        this.g = new w41(gx3Var);
        this.h = new lm(350L, gx3Var, t43.h);
    }

    public abstract void a(Canvas canvas, float f, float f2);

    public void b(boolean z) {
    }
}

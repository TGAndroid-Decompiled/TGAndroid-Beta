package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public abstract class q04 {
    public byte a;
    public float b;
    public float c;
    public float d = 0.0f;
    public int e = 0;
    public final RectF f = new RectF();
    public final m61 g;
    public final sn h;

    public q04(u04 u04Var) {
        this.g = new m61(u04Var);
        this.h = new sn(350L, u04Var, i63.h);
    }

    public abstract void a(Canvas canvas, float f, float f2);

    public void b(boolean z) {
    }
}

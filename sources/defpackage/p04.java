package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public abstract class p04 {
    public byte a;
    public float b;
    public float c;
    public float d = 0.0f;
    public int e = 0;
    public final RectF f = new RectF();
    public final l61 g;
    public final sn h;

    public p04(t04 t04Var) {
        this.g = new l61(t04Var);
        this.h = new sn(350L, t04Var, h63.h);
    }

    public abstract void a(Canvas canvas, float f, float f2);

    public void b(boolean z) {
    }
}

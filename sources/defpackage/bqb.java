package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class bqb {
    public final int a;
    public final he b;
    public final dd5 c;
    public int d;
    public int e;
    public final en f;
    public final en g;
    public boolean h;
    public aq7 i;
    public int j;

    public bqb(View view) {
        he heVar = new he(view, (byte) 5);
        this.a = mfe.w0;
        this.b = heVar;
        d93 d93Var = d93.h;
        this.f = new en(heVar, 350L, d93Var);
        this.g = new en(heVar, 350L, d93Var);
        dd5 dd5Var = new dd5();
        this.c = dd5Var;
        dd5Var.a = true;
        dd5Var.b = true;
        b(false);
        float O = an.O(2.0f);
        Paint paint = dd5Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = qsd.b;
        en enVar = this.g;
        en enVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = ord.v0(null, ord.Qk, false);
                    n = ord.v0(null, ord.Rk, false);
                } else {
                    aq7 aq7Var = this.i;
                    if (aq7Var != null) {
                        m = aq7Var.m(ord.I.o());
                        n = this.i.n(ord.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    enVar2.a(m, true);
                    enVar.a(n, true);
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        int a = enVar2.a(this.d, false);
        int a2 = enVar.a(this.e, false);
        dd5 dd5Var = this.c;
        dd5Var.d(a, a2, 0, 0);
        dd5Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return dd5Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = qsd.b;
        d(ord.v0(null, ord.Qk, false), ord.v0(null, ord.Rk, false), z);
    }

    public final void c(aq7 aq7Var, boolean z) {
        this.i = aq7Var;
        this.j = qsd.b;
        if (aq7Var != null) {
            this.h = false;
            d(aq7Var.m(ord.I.o()), aq7Var.n(ord.I.o()), z);
            return;
        }
        b(z);
    }

    public final void d(int i, int i2, boolean z) {
        this.d = i;
        this.e = i2;
        if (!z) {
            this.f.a(i, true);
            this.g.a(i2, true);
        }
        he heVar = this.b;
        if (heVar != null) {
            heVar.run();
        }
    }
}

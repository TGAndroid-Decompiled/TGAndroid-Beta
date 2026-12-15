package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class pgb {
    public final int a;
    public final gd b;
    public final j75 c;
    public int d;
    public int e;
    public final fm f;
    public final fm g;
    public boolean h;
    public aj7 i;
    public int j;

    public pgb(View view) {
        gd gdVar = new gd(view, (byte) 5);
        this.a = dlc.t0;
        this.b = gdVar;
        f73 f73Var = f73.h;
        this.f = new fm(gdVar, 350L, f73Var);
        this.g = new fm(gdVar, 350L, f73Var);
        j75 j75Var = new j75();
        this.c = j75Var;
        j75Var.a = true;
        j75Var.b = true;
        b(false);
        float O = bm.O(2.0f);
        Paint paint = j75Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = ezb.b;
        fm fmVar = this.g;
        fm fmVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = cyb.v0(null, cyb.Qk, false);
                    n = cyb.v0(null, cyb.Rk, false);
                } else {
                    aj7 aj7Var = this.i;
                    if (aj7Var != null) {
                        m = aj7Var.m(cyb.I.o());
                        n = this.i.n(cyb.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    fmVar2.a(m, true);
                    fmVar.a(n, true);
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
        int a = fmVar2.a(this.d, false);
        int a2 = fmVar.a(this.e, false);
        j75 j75Var = this.c;
        j75Var.d(a, a2, 0, 0);
        j75Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return j75Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = ezb.b;
        d(cyb.v0(null, cyb.Qk, false), cyb.v0(null, cyb.Rk, false), z);
    }

    public final void c(aj7 aj7Var, boolean z) {
        this.i = aj7Var;
        this.j = ezb.b;
        if (aj7Var != null) {
            this.h = false;
            d(aj7Var.m(cyb.I.o()), aj7Var.n(cyb.I.o()), z);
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
        gd gdVar = this.b;
        if (gdVar != null) {
            gdVar.run();
        }
    }
}

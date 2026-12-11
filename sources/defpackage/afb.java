package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class afb {
    public final int a;
    public final fd b;
    public final r65 c;
    public int d;
    public int e;
    public final em f;
    public final em g;
    public boolean h;
    public ai7 i;
    public int j;

    public afb(View view) {
        fd fdVar = new fd(view, (byte) 5);
        this.a = djc.t0;
        this.b = fdVar;
        r63 r63Var = r63.h;
        this.f = new em(fdVar, 350L, r63Var);
        this.g = new em(fdVar, 350L, r63Var);
        r65 r65Var = new r65();
        this.c = r65Var;
        r65Var.a = true;
        r65Var.b = true;
        b(false);
        float O = am.O(2.0f);
        Paint paint = r65Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = hxb.b;
        em emVar = this.g;
        em emVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = jwb.x0(null, jwb.Wk, false);
                    n = jwb.x0(null, jwb.Xk, false);
                } else {
                    ai7 ai7Var = this.i;
                    if (ai7Var != null) {
                        m = ai7Var.m(jwb.I.o());
                        n = this.i.n(jwb.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    emVar2.a(m, true);
                    emVar.a(n, true);
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
        int a = emVar2.a(this.d, false);
        int a2 = emVar.a(this.e, false);
        r65 r65Var = this.c;
        r65Var.d(a, a2, 0, 0);
        r65Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return r65Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = hxb.b;
        d(jwb.x0(null, jwb.Wk, false), jwb.x0(null, jwb.Xk, false), z);
    }

    public final void c(ai7 ai7Var, boolean z) {
        this.i = ai7Var;
        this.j = hxb.b;
        if (ai7Var != null) {
            this.h = false;
            d(ai7Var.m(jwb.I.o()), ai7Var.n(jwb.I.o()), z);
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
        fd fdVar = this.b;
        if (fdVar != null) {
            fdVar.run();
        }
    }
}

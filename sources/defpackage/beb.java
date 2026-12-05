package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class beb {
    public final int a;
    public final dd b;
    public final h55 c;
    public int d;
    public int e;
    public final tl f;
    public final tl g;
    public boolean h;
    public ah7 i;
    public int j;

    public beb(View view) {
        dd ddVar = new dd(view, (byte) 6);
        this.a = nic.t0;
        this.b = ddVar;
        j63 j63Var = j63.h;
        this.f = new tl(ddVar, 350L, j63Var);
        this.g = new tl(ddVar, 350L, j63Var);
        h55 h55Var = new h55();
        this.c = h55Var;
        h55Var.a = true;
        h55Var.b = true;
        b(false);
        float O = pl.O(2.0f);
        Paint paint = h55Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = jwb.b;
        tl tlVar = this.g;
        tl tlVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = lvb.w0(null, lvb.Yk, false);
                    n = lvb.w0(null, lvb.Zk, false);
                } else {
                    ah7 ah7Var = this.i;
                    if (ah7Var != null) {
                        m = ah7Var.m(lvb.I.o());
                        n = this.i.n(lvb.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    tlVar2.a(m, true);
                    tlVar.a(n, true);
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
        int a = tlVar2.a(this.d, false);
        int a2 = tlVar.a(this.e, false);
        h55 h55Var = this.c;
        h55Var.d(a, a2, 0, 0);
        h55Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return h55Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = jwb.b;
        d(lvb.w0(null, lvb.Yk, false), lvb.w0(null, lvb.Zk, false), z);
    }

    public final void c(ah7 ah7Var, boolean z) {
        this.i = ah7Var;
        this.j = jwb.b;
        if (ah7Var != null) {
            this.h = false;
            d(ah7Var.m(lvb.I.o()), ah7Var.n(lvb.I.o()), z);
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
        dd ddVar = this.b;
        if (ddVar != null) {
            ddVar.run();
        }
    }
}

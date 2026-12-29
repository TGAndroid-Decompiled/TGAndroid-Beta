package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class kgb {
    public final int a;
    public final de b;
    public final b95 c;
    public int d;
    public int e;
    public final rm f;
    public final rm g;
    public boolean h;
    public ck7 i;
    public int j;

    public kgb(View view) {
        de deVar = new de(view, (byte) 5);
        this.a = t9f.w0;
        this.b = deVar;
        i63 i63Var = i63.h;
        this.f = new rm(deVar, 350L, i63Var);
        this.g = new rm(deVar, 350L, i63Var);
        b95 b95Var = new b95();
        this.c = b95Var;
        b95Var.a = true;
        b95Var.b = true;
        b(false);
        float O = nm.O(2.0f);
        Paint paint = b95Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = ane.b;
        rm rmVar = this.g;
        rm rmVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = yle.v0(null, yle.Qk, false);
                    n = yle.v0(null, yle.Rk, false);
                } else {
                    ck7 ck7Var = this.i;
                    if (ck7Var != null) {
                        m = ck7Var.m(yle.I.o());
                        n = this.i.n(yle.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    rmVar2.a(m, true);
                    rmVar.a(n, true);
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        int a = rmVar2.a(this.d, false);
        int a2 = rmVar.a(this.e, false);
        b95 b95Var = this.c;
        b95Var.d(a, a2, 0, 0);
        b95Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return b95Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = ane.b;
        d(yle.v0(null, yle.Qk, false), yle.v0(null, yle.Rk, false), z);
    }

    public final void c(ck7 ck7Var, boolean z) {
        this.i = ck7Var;
        this.j = ane.b;
        if (ck7Var != null) {
            this.h = false;
            d(ck7Var.m(yle.I.o()), ck7Var.n(yle.I.o()), z);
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
        de deVar = this.b;
        if (deVar != null) {
            deVar.run();
        }
    }
}

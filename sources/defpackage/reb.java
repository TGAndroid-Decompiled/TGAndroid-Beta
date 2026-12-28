package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class reb {
    public final int a;
    public final de b;
    public final a95 c;
    public int d;
    public int e;
    public final rm f;
    public final rm g;
    public boolean h;
    public xi7 i;
    public int j;

    public reb(View view) {
        de deVar = new de(view, (byte) 5);
        this.a = b6f.w0;
        this.b = deVar;
        h63 h63Var = h63.h;
        this.f = new rm(deVar, 350L, h63Var);
        this.g = new rm(deVar, 350L, h63Var);
        a95 a95Var = new a95();
        this.c = a95Var;
        a95Var.a = true;
        a95Var.b = true;
        b(false);
        float O = nm.O(2.0f);
        Paint paint = a95Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = cke.b;
        rm rmVar = this.g;
        rm rmVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = aje.v0(null, aje.Qk, false);
                    n = aje.v0(null, aje.Rk, false);
                } else {
                    xi7 xi7Var = this.i;
                    if (xi7Var != null) {
                        m = xi7Var.m(aje.I.o());
                        n = this.i.n(aje.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    rmVar2.a(m, true);
                    rmVar.a(n, true);
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        int a = rmVar2.a(this.d, false);
        int a2 = rmVar.a(this.e, false);
        a95 a95Var = this.c;
        a95Var.d(a, a2, 0, 0);
        a95Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return a95Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = cke.b;
        d(aje.v0(null, aje.Qk, false), aje.v0(null, aje.Rk, false), z);
    }

    public final void c(xi7 xi7Var, boolean z) {
        this.i = xi7Var;
        this.j = cke.b;
        if (xi7Var != null) {
            this.h = false;
            d(xi7Var.m(aje.I.o()), xi7Var.n(aje.I.o()), z);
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

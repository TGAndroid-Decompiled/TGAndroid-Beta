package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class kcb {
    public final int a;
    public final cd b;
    public final x45 c;
    public int d;
    public int e;
    public final sl f;
    public final sl g;
    public boolean h;
    public og7 i;
    public int j;

    public kcb(View view) {
        cd cdVar = new cd(view, (byte) 6);
        this.a = xgc.t0;
        this.b = cdVar;
        j63 j63Var = j63.h;
        this.f = new sl(cdVar, 350L, j63Var);
        this.g = new sl(cdVar, 350L, j63Var);
        x45 x45Var = new x45();
        this.c = x45Var;
        x45Var.a = true;
        x45Var.b = true;
        b(false);
        float O = ol.O(2.0f);
        Paint paint = x45Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = uub.b;
        sl slVar = this.g;
        sl slVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = wtb.w0(null, wtb.Yk, false);
                    n = wtb.w0(null, wtb.Zk, false);
                } else {
                    og7 og7Var = this.i;
                    if (og7Var != null) {
                        m = og7Var.m(wtb.I.o());
                        n = this.i.n(wtb.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    slVar2.a(m, true);
                    slVar.a(n, true);
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
        int a = slVar2.a(this.d, false);
        int a2 = slVar.a(this.e, false);
        x45 x45Var = this.c;
        x45Var.d(a, a2, 0, 0);
        x45Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return x45Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = uub.b;
        d(wtb.w0(null, wtb.Yk, false), wtb.w0(null, wtb.Zk, false), z);
    }

    public final void c(og7 og7Var, boolean z) {
        this.i = og7Var;
        this.j = uub.b;
        if (og7Var != null) {
            this.h = false;
            d(og7Var.m(wtb.I.o()), og7Var.n(wtb.I.o()), z);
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
        cd cdVar = this.b;
        if (cdVar != null) {
            cdVar.run();
        }
    }
}

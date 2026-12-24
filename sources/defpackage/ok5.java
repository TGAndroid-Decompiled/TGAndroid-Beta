package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class ok5 extends ai9 {
    public final Context c;
    public final m6a d;
    public mk5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final pk5 x;

    public ok5(pk5 pk5Var, Context context) {
        this.x = pk5Var;
        this.c = context;
        m6a m6aVar = new m6a(true);
        this.d = m6aVar;
        m6aVar.a = new nk5(this);
    }

    @Override
    public final void A(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof xq6) {
            ((xq6) view).a();
        }
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        View view = cj9Var.a;
        if ((!(view instanceof xq6) || !this.x.V1.contains(Long.valueOf(((xq6) view).getUserId()))) && cj9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.f;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        if (i != this.w && i != this.s) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void f() {
        this.f = 1;
        m6a m6aVar = this.d;
        int size = m6aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = m6aVar.e.size();
        if (size2 != 0) {
            int i2 = this.f;
            this.w = i2;
            this.f = size2 + 1 + i2;
        } else {
            this.w = -1;
        }
        int i3 = this.f;
        this.f = i3 + 1;
        this.r = i3;
        super.f();
    }

    @Override
    public final void t(defpackage.cj9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ok5.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        xq6 xq6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    xq6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new oi9(-1, bm.M(56.0f)));
                    xq6Var = view;
                }
            } else {
                ?? ec5Var = new ec5(context, null);
                r1c.h(p0c.Sg, null, ec5Var);
                ec5Var.setTextColor(p0c.zh);
                xq6Var = ec5Var;
            }
        } else {
            xq6 xq6Var2 = new xq6(2, 2, null, this.c, false);
            xq6Var2.setCustomRightImage(2131232206);
            xq6Var2.setNameColor(p0c.v0(null, p0c.Wg, false));
            int v0 = p0c.v0(null, p0c.Ug, false);
            int v02 = p0c.v0(null, p0c.Yg, false);
            xq6Var2.P = true;
            xq6Var2.I = v0;
            xq6Var2.J = v02;
            xq6Var2.setDividerColor(p0c.ch);
            xq6Var = xq6Var2;
        }
        return new cj9(xq6Var);
    }
}

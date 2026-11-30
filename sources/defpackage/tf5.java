package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class tf5 extends qa9 {
    public final Context c;
    public final jz9 d;
    public rf5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final uf5 x;

    public tf5(uf5 uf5Var, Context context) {
        this.x = uf5Var;
        this.c = context;
        jz9 jz9Var = new jz9(true);
        this.d = jz9Var;
        jz9Var.a = new sf5(this);
    }

    @Override
    public final void A(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof ul6) {
            ((ul6) view).a();
        }
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        View view = ub9Var.a;
        if ((!(view instanceof ul6) || !this.x.Z1.contains(Long.valueOf(((ul6) view).getUserId()))) && ub9Var.f == 0) {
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
        jz9 jz9Var = this.d;
        int size = jz9Var.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = jz9Var.e.size();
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
    public final void t(defpackage.ub9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf5.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        ul6 ul6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    ul6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new gb9(-1, hl.M(56.0f)));
                    ul6Var = view;
                }
            } else {
                ?? p75Var = new p75(context, null);
                vsb.h(xrb.ah, null, p75Var);
                p75Var.setTextColor(xrb.Hh);
                ul6Var = p75Var;
            }
        } else {
            ul6 ul6Var2 = new ul6(this.c, 2, 2, false, null);
            ul6Var2.setCustomRightImage(2131232200);
            ul6Var2.setNameColor(xrb.w0(null, xrb.eh, false));
            int w0 = xrb.w0(null, xrb.ch, false);
            int w02 = xrb.w0(null, xrb.gh, false);
            ul6Var2.P = true;
            ul6Var2.I = w0;
            ul6Var2.J = w02;
            ul6Var2.setDividerColor(xrb.kh);
            ul6Var = ul6Var2;
        }
        return new ub9(ul6Var);
    }
}

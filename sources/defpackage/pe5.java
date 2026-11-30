package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class pe5 extends k99 {
    public final Context c;
    public final cy9 d;
    public ne5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final qe5 x;

    public pe5(qe5 qe5Var, Context context) {
        this.x = qe5Var;
        this.c = context;
        cy9 cy9Var = new cy9(true);
        this.d = cy9Var;
        cy9Var.a = new oe5(this);
    }

    @Override
    public final void A(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof qk6) {
            ((qk6) view).a();
        }
    }

    @Override
    public final boolean D(na9 na9Var) {
        View view = na9Var.a;
        if ((!(view instanceof qk6) || !this.x.Z1.contains(Long.valueOf(((qk6) view).getUserId()))) && na9Var.f == 0) {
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
        cy9 cy9Var = this.d;
        int size = cy9Var.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = cy9Var.e.size();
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
    public final void t(defpackage.na9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pe5.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        qk6 qk6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    qk6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new z99(-1, gl.M(56.0f)));
                    qk6Var = view;
                }
            } else {
                ?? m65Var = new m65(context, null);
                nrb.h(pqb.ah, null, m65Var);
                m65Var.setTextColor(pqb.Hh);
                qk6Var = m65Var;
            }
        } else {
            qk6 qk6Var2 = new qk6(this.c, 2, 2, false, null);
            qk6Var2.setCustomRightImage(2131232200);
            qk6Var2.setNameColor(pqb.w0(null, pqb.eh, false));
            int w0 = pqb.w0(null, pqb.ch, false);
            int w02 = pqb.w0(null, pqb.gh, false);
            qk6Var2.P = true;
            qk6Var2.I = w0;
            qk6Var2.J = w02;
            qk6Var2.setDividerColor(pqb.kh);
            qk6Var = qk6Var2;
        }
        return new na9(qk6Var);
    }
}

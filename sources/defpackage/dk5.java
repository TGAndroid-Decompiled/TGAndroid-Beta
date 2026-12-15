package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class dk5 extends fg9 {
    public final Context c;
    public final s4a d;
    public bk5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final ek5 x;

    public dk5(ek5 ek5Var, Context context) {
        this.x = ek5Var;
        this.c = context;
        s4a s4aVar = new s4a(true);
        this.d = s4aVar;
        s4aVar.a = new ck5(this);
    }

    @Override
    public final void A(hh9 hh9Var) {
        View view = hh9Var.a;
        if (view instanceof hq6) {
            ((hq6) view).a();
        }
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        View view = hh9Var.a;
        if ((!(view instanceof hq6) || !this.x.V1.contains(Long.valueOf(((hq6) view).getUserId()))) && hh9Var.f == 0) {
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
        s4a s4aVar = this.d;
        int size = s4aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = s4aVar.e.size();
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
    public final void t(defpackage.hh9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk5.t(hh9, int):void");
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        hq6 hq6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    hq6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new tg9(-1, bm.M(56.0f)));
                    hq6Var = view;
                }
            } else {
                ?? yb5Var = new yb5(context, null);
                izb.h(gyb.Sg, null, yb5Var);
                yb5Var.setTextColor(gyb.zh);
                hq6Var = yb5Var;
            }
        } else {
            hq6 hq6Var2 = new hq6(this.c, 2, 2, false, null);
            hq6Var2.setCustomRightImage(2131232202);
            hq6Var2.setNameColor(gyb.v0(null, gyb.Wg, false));
            int v0 = gyb.v0(null, gyb.Ug, false);
            int v02 = gyb.v0(null, gyb.Yg, false);
            hq6Var2.P = true;
            hq6Var2.I = v0;
            hq6Var2.J = v02;
            hq6Var2.setDividerColor(gyb.ch);
            hq6Var = hq6Var2;
        }
        return new hh9(hq6Var);
    }
}

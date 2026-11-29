package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class kf5 extends t99 {
    public final Context c;
    public final ky9 d;
    public if5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final lf5 x;

    public kf5(lf5 lf5Var, Context context) {
        this.x = lf5Var;
        this.c = context;
        ky9 ky9Var = new ky9(true);
        this.d = ky9Var;
        ky9Var.a = new jf5(this);
    }

    @Override
    public final void A(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof ll6) {
            ((ll6) view).a();
        }
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        View view = xa9Var.a;
        if ((!(view instanceof ll6) || !this.x.Z1.contains(Long.valueOf(((ll6) view).getUserId()))) && xa9Var.f == 0) {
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
        ky9 ky9Var = this.d;
        int size = ky9Var.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = ky9Var.e.size();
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
    public final void t(defpackage.xa9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf5.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        ll6 ll6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    ll6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new ja9(-1, hm.L(56.0f)));
                    ll6Var = view;
                }
            } else {
                ?? h75Var = new h75(context, null);
                asb.h(brb.ah, null, h75Var);
                h75Var.setTextColor(brb.Hh);
                ll6Var = h75Var;
            }
        } else {
            ll6 ll6Var2 = new ll6(this.c, 2, 2, false, null);
            ll6Var2.setCustomRightImage(2131232198);
            ll6Var2.setNameColor(brb.w0(null, brb.eh, false));
            int w0 = brb.w0(null, brb.ch, false);
            int w02 = brb.w0(null, brb.gh, false);
            ll6Var2.P = true;
            ll6Var2.I = w0;
            ll6Var2.J = w02;
            ll6Var2.setDividerColor(brb.kh);
            ll6Var = ll6Var2;
        }
        return new xa9(ll6Var);
    }
}

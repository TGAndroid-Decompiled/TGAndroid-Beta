package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class tg1 extends vb9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final vg1 n;

    public tg1(vg1 vg1Var, Context context) {
        this.n = vg1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        vg1 vg1Var = this.n;
        ArrayList arrayList = vg1Var.t0;
        if (!arrayList.isEmpty()) {
            if (!vg1Var.v0) {
                int i = this.d;
                this.d = i + 1;
                this.e = i;
            } else {
                this.e = -1;
            }
            int i2 = this.d;
            this.f = i2;
            int size = arrayList.size() + i2;
            this.d = size;
            this.h = size;
            return;
        }
        this.e = -1;
        this.f = -1;
        this.h = -1;
    }

    @Override
    public final int b() {
        return this.d;
    }

    @Override
    public final long c(int i) {
        if (i >= this.f && i < this.h) {
            ArrayList arrayList = this.n.t0;
            return ((z77) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
        } else if (i == this.e) {
            return 2L;
        } else {
            return 5L;
        }
    }

    @Override
    public final int d(int i) {
        if (i >= this.f && i < this.h) {
            ArrayList arrayList = this.n.t0;
            return na2.c((z77) arrayList.get((arrayList.size() - (i - this.f)) - 1)).ordinal();
        }
        na2 na2Var = na2.a;
        return 4;
    }

    @Override
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.rc9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg1.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        wue wueVar;
        oc2 oc2Var;
        int i2;
        View hc2Var;
        vg1 vg1Var = this.n;
        ArrayList arrayList = vg1Var.h;
        na2 na2Var = na2.P[i];
        na2 na2Var2 = na2.a;
        Context context = this.c;
        if (na2Var == na2Var2) {
            if (arrayList.isEmpty()) {
                i2 = ((e) vg1Var).currentAccount;
                hc2Var = new hc2(context, i2);
            } else {
                arrayList.remove(0);
                hc2Var = (View) arrayList.get(0);
            }
            hc2 hc2Var2 = (hc2) hc2Var;
            hc2Var2.setDelegate(new pg1(this));
            hc2Var2.setAllowAssistant(true);
            oc2Var = hc2Var;
        } else if (na2Var.b()) {
            wl1 y = wl1.y(context, na2Var, false, null);
            y.setAlwaysVisibleToUser(true);
            y.setDelegate(new rg1(this));
            oc2Var = y;
        } else if (na2Var == na2.c) {
            oc2Var = new if2(context, null);
        } else if (na2Var == na2.s) {
            wueVar = ((e) vg1Var).resourceProvider;
            oc2 oc2Var2 = new oc2(context, wueVar);
            oc2Var2.setDelegate(new dig(this));
            oc2Var = oc2Var2;
        } else {
            oc2Var = new kb2(context, null);
        }
        return zo6.j(oc2Var, oc2Var, -1, -2);
    }

    @Override
    public final void y(rc9 rc9Var) {
        View view = rc9Var.a;
        if ((view instanceof hc2) || (view instanceof wl1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new sg1(this, view, rc9Var, (byte) 0));
        }
        if (view instanceof hc2) {
            hc2 hc2Var = (hc2) view;
            hc2Var.getMessageObject();
            hc2Var.setBackgroundDrawable(null);
            hc2Var.C3(true, false);
            hc2Var.setHighlighted(false);
        }
    }
}

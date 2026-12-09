package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class eh1 extends mf9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final hh1 n;

    public eh1(hh1 hh1Var, Context context) {
        this.n = hh1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        hh1 hh1Var = this.n;
        ArrayList arrayList = hh1Var.q0;
        if (!arrayList.isEmpty()) {
            if (!hh1Var.s0) {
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
            ArrayList arrayList = this.n.q0;
            return ((pa7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
        } else if (i == this.e) {
            return 2L;
        } else {
            return 5L;
        }
    }

    @Override
    public final int d(int i) {
        if (i >= this.f && i < this.h) {
            ArrayList arrayList = this.n.q0;
            return ((pa7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).U;
        }
        return 4;
    }

    @Override
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.ig9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eh1.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        iwb iwbVar;
        de2 de2Var;
        int i2;
        View view;
        hh1 hh1Var = this.n;
        ArrayList arrayList = hh1Var.h;
        Context context = this.c;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                i2 = ((e) hh1Var).currentAccount;
                view = new vd2(context, i2);
            } else {
                arrayList.remove(0);
                view = (View) arrayList.get(0);
            }
            vd2 vd2Var = (vd2) view;
            vd2Var.setDelegate(new zg1(this));
            vd2Var.setAllowAssistant(true);
            de2Var = view;
        } else if (i == 1) {
            pm1 pm1Var = new pm1(context);
            pm1Var.setDelegate(new ch1(this));
            de2Var = pm1Var;
        } else if (i == 2) {
            de2Var = new ah2(context, null);
        } else if (i == 10) {
            iwbVar = ((e) hh1Var).resourceProvider;
            de2 de2Var2 = new de2(context, iwbVar);
            de2Var2.setDelegate(new oo6(this));
            de2Var = de2Var2;
        } else {
            de2Var = new ad2(context, null);
        }
        return j07.h(de2Var, de2Var, -1, -2);
    }

    @Override
    public final void y(ig9 ig9Var) {
        View view = ig9Var.a;
        if ((view instanceof vd2) || (view instanceof pm1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new dh1(this, view, ig9Var, (byte) 0));
        }
        if (view instanceof vd2) {
            vd2 vd2Var = (vd2) view;
            vd2Var.getMessageObject();
            vd2Var.setBackgroundDrawable(null);
            vd2Var.k3(true, false);
            vd2Var.setHighlighted(false);
        }
    }
}

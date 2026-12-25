package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class vi1 extends zn9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final yi1 n;

    public vi1(yi1 yi1Var, Context context) {
        this.n = yi1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        yi1 yi1Var = this.n;
        ArrayList arrayList = yi1Var.t0;
        if (!arrayList.isEmpty()) {
            if (!yi1Var.v0) {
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
            return ((qh7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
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
            return ee2.c((qh7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).ordinal();
        }
        ee2 ee2Var = ee2.a;
        return 4;
    }

    @Override
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.vo9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vi1.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        z6c z6cVar;
        lg2 lg2Var;
        int i2;
        View dg2Var;
        yi1 yi1Var = this.n;
        ArrayList arrayList = yi1Var.h;
        ee2 ee2Var = ee2.P[i];
        ee2 ee2Var2 = ee2.a;
        Context context = this.c;
        if (ee2Var == ee2Var2) {
            if (arrayList.isEmpty()) {
                i2 = ((e) yi1Var).currentAccount;
                dg2Var = new dg2(context, i2);
            } else {
                arrayList.remove(0);
                dg2Var = (View) arrayList.get(0);
            }
            dg2 dg2Var2 = (dg2) dg2Var;
            dg2Var2.setDelegate(new ri1(this));
            dg2Var2.setAllowAssistant(true);
            lg2Var = dg2Var;
        } else if (ee2Var.b()) {
            do1 z = do1.z(context, ee2Var, false, null);
            z.setAlwaysVisibleToUser(true);
            z.setDelegate(new ti1(this));
            lg2Var = z;
        } else if (ee2Var == ee2.c) {
            lg2Var = new oj2(context, null);
        } else if (ee2Var == ee2.s) {
            z6cVar = ((e) yi1Var).resourceProvider;
            lg2 lg2Var2 = new lg2(context, z6cVar);
            lg2Var2.setDelegate(new wvd(this, (byte) 16));
            lg2Var = lg2Var2;
        } else {
            lg2Var = new gf2(context, null);
        }
        return jz6.h(lg2Var, lg2Var, -1, -2);
    }

    @Override
    public final void y(vo9 vo9Var) {
        View view = vo9Var.a;
        if ((view instanceof dg2) || (view instanceof do1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new ui1(this, view, vo9Var, (byte) 0));
        }
        if (view instanceof dg2) {
            dg2 dg2Var = (dg2) view;
            dg2Var.getMessageObject();
            dg2Var.setBackgroundDrawable(null);
            dg2Var.z3(true, false);
            dg2Var.setHighlighted(false);
        }
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ih1 extends gh9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final kh1 n;

    public ih1(kh1 kh1Var, Context context) {
        this.n = kh1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        kh1 kh1Var = this.n;
        ArrayList arrayList = kh1Var.t0;
        if (!arrayList.isEmpty()) {
            if (!kh1Var.v0) {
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
            return ((dc7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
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
            return vb2.c((dc7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).ordinal();
        }
        vb2 vb2Var = vb2.a;
        return 4;
    }

    @Override
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.ci9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih1.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        ule uleVar;
        xd2 xd2Var;
        int i2;
        View pd2Var;
        kh1 kh1Var = this.n;
        ArrayList arrayList = kh1Var.h;
        vb2 vb2Var = vb2.P[i];
        vb2 vb2Var2 = vb2.a;
        Context context = this.c;
        if (vb2Var == vb2Var2) {
            if (arrayList.isEmpty()) {
                i2 = ((e) kh1Var).currentAccount;
                pd2Var = new pd2(context, i2);
            } else {
                arrayList.remove(0);
                pd2Var = (View) arrayList.get(0);
            }
            pd2 pd2Var2 = (pd2) pd2Var;
            pd2Var2.setDelegate(new eh1(this));
            pd2Var2.setAllowAssistant(true);
            xd2Var = pd2Var;
        } else if (vb2Var.b()) {
            pm1 z = pm1.z(context, vb2Var, false, null);
            z.setAlwaysVisibleToUser(true);
            z.setDelegate(new gh1(this));
            xd2Var = z;
        } else if (vb2Var == vb2.c) {
            xd2Var = new vg2(context, null);
        } else if (vb2Var == vb2.s) {
            uleVar = ((e) kh1Var).resourceProvider;
            xd2 xd2Var2 = new xd2(context, uleVar);
            xd2Var2.setDelegate(new oag(this));
            xd2Var = xd2Var2;
        } else {
            xd2Var = new sc2(context, null);
        }
        return zt6.i(xd2Var, xd2Var, -1, -2);
    }

    @Override
    public final void y(ci9 ci9Var) {
        View view = ci9Var.a;
        if ((view instanceof pd2) || (view instanceof pm1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new hh1(this, view, ci9Var, (byte) 0));
        }
        if (view instanceof pd2) {
            pd2 pd2Var = (pd2) view;
            pd2Var.getMessageObject();
            pd2Var.setBackgroundDrawable(null);
            pd2Var.C3(true, false);
            pd2Var.setHighlighted(false);
        }
    }
}

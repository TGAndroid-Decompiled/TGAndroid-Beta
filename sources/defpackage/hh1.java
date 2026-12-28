package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class hh1 extends of9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final jh1 n;

    public hh1(jh1 jh1Var, Context context) {
        this.n = jh1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        jh1 jh1Var = this.n;
        ArrayList arrayList = jh1Var.t0;
        if (!arrayList.isEmpty()) {
            if (!jh1Var.v0) {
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
            return ((xa7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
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
            return ub2.c((xa7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).ordinal();
        }
        ub2 ub2Var = ub2.a;
        return 4;
    }

    @Override
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.kg9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hh1.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        wie wieVar;
        wd2 wd2Var;
        int i2;
        View od2Var;
        jh1 jh1Var = this.n;
        ArrayList arrayList = jh1Var.h;
        ub2 ub2Var = ub2.P[i];
        ub2 ub2Var2 = ub2.a;
        Context context = this.c;
        if (ub2Var == ub2Var2) {
            if (arrayList.isEmpty()) {
                i2 = ((e) jh1Var).currentAccount;
                od2Var = new od2(context, i2);
            } else {
                arrayList.remove(0);
                od2Var = (View) arrayList.get(0);
            }
            od2 od2Var2 = (od2) od2Var;
            od2Var2.setDelegate(new dh1(this));
            od2Var2.setAllowAssistant(true);
            wd2Var = od2Var;
        } else if (ub2Var.b()) {
            om1 z = om1.z(context, ub2Var, false, null);
            z.setAlwaysVisibleToUser(true);
            z.setDelegate(new fh1(this));
            wd2Var = z;
        } else if (ub2Var == ub2.c) {
            wd2Var = new ug2(context, null);
        } else if (ub2Var == ub2.s) {
            wieVar = ((e) jh1Var).resourceProvider;
            wd2 wd2Var2 = new wd2(context, wieVar);
            wd2Var2.setDelegate(new u6g(this));
            wd2Var = wd2Var2;
        } else {
            wd2Var = new rc2(context, null);
        }
        return ss6.i(wd2Var, wd2Var, -1, -2);
    }

    @Override
    public final void y(kg9 kg9Var) {
        View view = kg9Var.a;
        if ((view instanceof od2) || (view instanceof om1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new gh1(this, view, kg9Var, (byte) 0));
        }
        if (view instanceof od2) {
            od2 od2Var = (od2) view;
            od2Var.getMessageObject();
            od2Var.setBackgroundDrawable(null);
            od2Var.A3(true, false);
            od2Var.setHighlighted(false);
        }
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ah1 extends ie9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final dh1 n;

    public ah1(dh1 dh1Var, Context context) {
        this.n = dh1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        dh1 dh1Var = this.n;
        ArrayList arrayList = dh1Var.q0;
        if (!arrayList.isEmpty()) {
            if (!dh1Var.s0) {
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
            return ((k97) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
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
            return ((k97) arrayList.get((arrayList.size() - (i - this.f)) - 1)).U;
        }
        return 4;
    }

    @Override
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.ef9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah1.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        nvb nvbVar;
        yd2 yd2Var;
        int i2;
        View view;
        dh1 dh1Var = this.n;
        ArrayList arrayList = dh1Var.h;
        Context context = this.c;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                i2 = ((e) dh1Var).currentAccount;
                view = new qd2(context, i2);
            } else {
                arrayList.remove(0);
                view = (View) arrayList.get(0);
            }
            qd2 qd2Var = (qd2) view;
            qd2Var.setDelegate(new vg1(this));
            qd2Var.setAllowAssistant(true);
            yd2Var = view;
        } else if (i == 1) {
            km1 km1Var = new km1(context);
            km1Var.setDelegate(new yg1(this));
            yd2Var = km1Var;
        } else if (i == 2) {
            yd2Var = new wg2(context, null);
        } else if (i == 10) {
            nvbVar = ((e) dh1Var).resourceProvider;
            yd2 yd2Var2 = new yd2(context, nvbVar);
            yd2Var2.setDelegate(new in6(this));
            yd2Var = yd2Var2;
        } else {
            yd2Var = new vc2(context, null);
        }
        return ez6.h(yd2Var, yd2Var, -1, -2);
    }

    @Override
    public final void y(ef9 ef9Var) {
        View view = ef9Var.a;
        if ((view instanceof qd2) || (view instanceof km1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new zg1(this, view, ef9Var, (byte) 0));
        }
        if (view instanceof qd2) {
            qd2 qd2Var = (qd2) view;
            qd2Var.getMessageObject();
            qd2Var.setBackgroundDrawable(null);
            qd2Var.k3(true, false);
            qd2Var.setHighlighted(false);
        }
    }
}

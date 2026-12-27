package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ri1 extends to9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final ui1 n;

    public ri1(ui1 ui1Var, Context context) {
        this.n = ui1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        ui1 ui1Var = this.n;
        ArrayList arrayList = ui1Var.t0;
        if (!arrayList.isEmpty()) {
            if (!ui1Var.v0) {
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
            return ((vh7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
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
            return xd2.c((vh7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).ordinal();
        }
        xd2 xd2Var = xd2.a;
        return 4;
    }

    @Override
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.pp9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ri1.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        krd krdVar;
        eg2 eg2Var;
        int i2;
        View wf2Var;
        ui1 ui1Var = this.n;
        ArrayList arrayList = ui1Var.h;
        xd2 xd2Var = xd2.P[i];
        xd2 xd2Var2 = xd2.a;
        Context context = this.c;
        if (xd2Var == xd2Var2) {
            if (arrayList.isEmpty()) {
                i2 = ((e) ui1Var).currentAccount;
                wf2Var = new wf2(context, i2);
            } else {
                arrayList.remove(0);
                wf2Var = (View) arrayList.get(0);
            }
            wf2 wf2Var2 = (wf2) wf2Var;
            wf2Var2.setDelegate(new ni1(this));
            wf2Var2.setAllowAssistant(true);
            eg2Var = wf2Var;
        } else if (xd2Var.b()) {
            zn1 x = zn1.x(context, xd2Var, false, null);
            x.setAlwaysVisibleToUser(true);
            x.setDelegate(new pi1(this));
            eg2Var = x;
        } else if (xd2Var == xd2.c) {
            eg2Var = new hj2(context, null);
        } else if (xd2Var == xd2.s) {
            krdVar = ((e) ui1Var).resourceProvider;
            eg2 eg2Var2 = new eg2(context, krdVar);
            eg2Var2.setDelegate(new mgf(this, (byte) 16));
            eg2Var = eg2Var2;
        } else {
            eg2Var = new ze2(context, null);
        }
        return qz6.h(eg2Var, eg2Var, -1, -2);
    }

    @Override
    public final void y(pp9 pp9Var) {
        View view = pp9Var.a;
        if ((view instanceof wf2) || (view instanceof zn1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new qi1(this, view, pp9Var, (byte) 0));
        }
        if (view instanceof wf2) {
            wf2 wf2Var = (wf2) view;
            wf2Var.getMessageObject();
            wf2Var.setBackgroundDrawable(null);
            wf2Var.A3(true, false);
            wf2Var.setHighlighted(false);
        }
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ug1 extends yd9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final xg1 n;

    public ug1(xg1 xg1Var, Context context) {
        this.n = xg1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        xg1 xg1Var = this.n;
        ArrayList arrayList = xg1Var.q0;
        if (!arrayList.isEmpty()) {
            if (!xg1Var.s0) {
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
            return ((e97) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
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
            return ((e97) arrayList.get((arrayList.size() - (i - this.f)) - 1)).U;
        }
        return 4;
    }

    @Override
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.ue9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ug1.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        hvb hvbVar;
        td2 td2Var;
        int i2;
        View view;
        xg1 xg1Var = this.n;
        ArrayList arrayList = xg1Var.h;
        Context context = this.c;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                i2 = ((e) xg1Var).currentAccount;
                view = new ld2(context, i2);
            } else {
                arrayList.remove(0);
                view = (View) arrayList.get(0);
            }
            ld2 ld2Var = (ld2) view;
            ld2Var.setDelegate(new pg1(this));
            ld2Var.setAllowAssistant(true);
            td2Var = view;
        } else if (i == 1) {
            em1 em1Var = new em1(context);
            em1Var.setDelegate(new sg1(this));
            td2Var = em1Var;
        } else if (i == 2) {
            td2Var = new rg2(context, null);
        } else if (i == 10) {
            hvbVar = ((e) xg1Var).resourceProvider;
            td2 td2Var2 = new td2(context, hvbVar);
            td2Var2.setDelegate(new ghd(this));
            td2Var = td2Var2;
        } else {
            td2Var = new qc2(context, null);
        }
        return wx6.h(td2Var, td2Var, -1, -2);
    }

    @Override
    public final void y(ue9 ue9Var) {
        View view = ue9Var.a;
        if ((view instanceof ld2) || (view instanceof em1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new tg1(this, view, ue9Var, (byte) 0));
        }
        if (view instanceof ld2) {
            ld2 ld2Var = (ld2) view;
            ld2Var.getMessageObject();
            ld2Var.setBackgroundDrawable(null);
            ld2Var.n3(true, false);
            ld2Var.setHighlighted(false);
        }
    }
}

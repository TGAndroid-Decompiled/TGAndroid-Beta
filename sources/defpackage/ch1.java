package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ch1 extends df9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final fh1 n;

    public ch1(fh1 fh1Var, Context context) {
        this.n = fh1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        fh1 fh1Var = this.n;
        ArrayList arrayList = fh1Var.q0;
        if (!arrayList.isEmpty()) {
            if (!fh1Var.s0) {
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
            return ((ca7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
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
            return ((ca7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).U;
        }
        return 4;
    }

    @Override
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.zf9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ch1.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        ewb ewbVar;
        be2 be2Var;
        int i2;
        View view;
        fh1 fh1Var = this.n;
        ArrayList arrayList = fh1Var.h;
        Context context = this.c;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                i2 = ((e) fh1Var).currentAccount;
                view = new td2(context, i2);
            } else {
                arrayList.remove(0);
                view = (View) arrayList.get(0);
            }
            td2 td2Var = (td2) view;
            td2Var.setDelegate(new xg1(this));
            td2Var.setAllowAssistant(true);
            be2Var = view;
        } else if (i == 1) {
            mm1 mm1Var = new mm1(context);
            mm1Var.setDelegate(new ah1(this));
            be2Var = mm1Var;
        } else if (i == 2) {
            be2Var = new zg2(context, null);
        } else if (i == 10) {
            ewbVar = ((e) fh1Var).resourceProvider;
            be2 be2Var2 = new be2(context, ewbVar);
            be2Var2.setDelegate(new xhd(this));
            be2Var = be2Var2;
        } else {
            be2Var = new yc2(context, null);
        }
        return xz6.h(be2Var, be2Var, -1, -2);
    }

    @Override
    public final void y(zf9 zf9Var) {
        View view = zf9Var.a;
        if ((view instanceof td2) || (view instanceof mm1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new bh1(this, view, zf9Var, (byte) 0));
        }
        if (view instanceof td2) {
            td2 td2Var = (td2) view;
            td2Var.getMessageObject();
            td2Var.setBackgroundDrawable(null);
            td2Var.o3(true, false);
            td2Var.setHighlighted(false);
        }
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class tg1 extends aa9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final wg1 n;

    public tg1(wg1 wg1Var, Context context) {
        this.n = wg1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        wg1 wg1Var = this.n;
        ArrayList arrayList = wg1Var.q0;
        if (!arrayList.isEmpty()) {
            if (!wg1Var.s0) {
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
            return ((s67) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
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
            return ((s67) arrayList.get((arrayList.size() - (i - this.f)) - 1)).U;
        }
        return 4;
    }

    @Override
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void l(int i, int i2) {
        D(false);
        try {
            super.l(i, i2);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.xa9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg1.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        wqb wqbVar;
        jd2 jd2Var;
        int i2;
        View view;
        wg1 wg1Var = this.n;
        ArrayList arrayList = wg1Var.h;
        Context context = this.c;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                i2 = ((e) wg1Var).currentAccount;
                view = new bd2(context, i2);
            } else {
                arrayList.remove(0);
                view = (View) arrayList.get(0);
            }
            bd2 bd2Var = (bd2) view;
            bd2Var.setDelegate(new og1(this));
            bd2Var.setAllowAssistant(true);
            jd2Var = view;
        } else if (i == 1) {
            dm1 dm1Var = new dm1(context);
            dm1Var.setDelegate(new rg1(this));
            jd2Var = dm1Var;
        } else if (i == 2) {
            jd2Var = new hg2(context, null);
        } else if (i == 10) {
            wqbVar = ((e) wg1Var).resourceProvider;
            jd2 jd2Var2 = new jd2(context, wqbVar);
            jd2Var2.setDelegate(new jcd(this, (byte) 17));
            jd2Var = jd2Var2;
        } else {
            jd2Var = new gc2(context, null);
        }
        return ow6.h(jd2Var, jd2Var, -1, -2);
    }

    @Override
    public final void y(xa9 xa9Var) {
        View view = xa9Var.a;
        if ((view instanceof bd2) || (view instanceof dm1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new sg1(this, view, xa9Var));
        }
        if (view instanceof bd2) {
            bd2 bd2Var = (bd2) view;
            bd2Var.getMessageObject();
            bd2Var.setBackgroundDrawable(null);
            bd2Var.n3(true, false);
            bd2Var.setHighlighted(false);
        }
    }
}

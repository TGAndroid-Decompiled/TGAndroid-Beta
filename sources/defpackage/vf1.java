package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class vf1 extends r99 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final yf1 n;

    public vf1(yf1 yf1Var, Context context) {
        this.n = yf1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        yf1 yf1Var = this.n;
        ArrayList arrayList = yf1Var.q0;
        if (!arrayList.isEmpty()) {
            if (!yf1Var.s0) {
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
            return ((y57) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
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
            return ((y57) arrayList.get((arrayList.size() - (i - this.f)) - 1)).U;
        }
        return 4;
    }

    @Override
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void l(int i, int i2) {
        D(false);
        try {
            super.l(i, i2);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.na9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf1.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        kqb kqbVar;
        mc2 mc2Var;
        int i2;
        View view;
        yf1 yf1Var = this.n;
        ArrayList arrayList = yf1Var.h;
        Context context = this.c;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                i2 = ((e) yf1Var).currentAccount;
                view = new ec2(context, i2);
            } else {
                arrayList.remove(0);
                view = (View) arrayList.get(0);
            }
            ec2 ec2Var = (ec2) view;
            ec2Var.setDelegate(new qf1(this));
            ec2Var.setAllowAssistant(true);
            mc2Var = view;
        } else if (i == 1) {
            fl1 fl1Var = new fl1(context);
            fl1Var.setDelegate(new tf1(this));
            mc2Var = fl1Var;
        } else if (i == 2) {
            mc2Var = new kf2(context, null);
        } else if (i == 10) {
            kqbVar = ((e) yf1Var).resourceProvider;
            mc2 mc2Var2 = new mc2(context, kqbVar);
            mc2Var2.setDelegate(new wbd(this, (byte) 17));
            mc2Var = mc2Var2;
        } else {
            mc2Var = new jb2(context, null);
        }
        return uv6.h(mc2Var, mc2Var, -1, -2);
    }

    @Override
    public final void y(na9 na9Var) {
        View view = na9Var.a;
        if ((view instanceof ec2) || (view instanceof fl1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new uf1(this, view, na9Var));
        }
        if (view instanceof ec2) {
            ec2 ec2Var = (ec2) view;
            ec2Var.getMessageObject();
            ec2Var.setBackgroundDrawable(null);
            ec2Var.n3(true, false);
            ec2Var.setHighlighted(false);
        }
    }
}

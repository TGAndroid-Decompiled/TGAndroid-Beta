package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class dg4 extends la {
    public final eg4 d;

    public dg4(eg4 eg4Var) {
        this.d = eg4Var;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i != 8 && i != 7) {
            return false;
        }
        return true;
    }

    public final aa9 F() {
        return this.d.n1.getAdapter();
    }

    @Override
    public final int b() {
        return this.d.Z1.size();
    }

    @Override
    public final int d(int i) {
        return ((ig4) this.d.Z1.get(i)).a;
    }

    @Override
    public final void f() {
        F().f();
    }

    @Override
    public final void g(int i) {
        F().g(i + 1);
    }

    @Override
    public final void j(int i, int i2) {
        F().j(i + 1, i2);
    }

    @Override
    public final void l(int i, int i2) {
        F().l(i + 1, i2);
    }

    @Override
    public final void n(int i, int i2, Object obj) {
        F().n(i + 1, i2, obj);
    }

    @Override
    public final void p(int i, int i2) {
        F().p(i + 1, i2);
    }

    @Override
    public final void q(int i, int i2) {
        F().q(i + 1, i2);
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        int i2;
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        ArrayList arrayList = this.d.Z1;
        ig4 ig4Var = (ig4) arrayList.get(i);
        int i4 = i + 1;
        if (i4 < arrayList.size() && (i2 = ((ig4) arrayList.get(i4)).a) != 3 && i2 != 6) {
            z = true;
        } else {
            z = false;
        }
        if (i3 == 7) {
            ((lg4) view).e(ig4Var.m, z);
        } else if (i3 != 6 && i3 != 3) {
            if (i3 != 0 && i3 == 8) {
                ag4 ag4Var = (ag4) view;
                ag4Var.a.setText(nd6.M0(2131751647, null));
                if (ag4Var.c != z) {
                    ag4Var.c = z;
                    ag4Var.setWillNotDraw(!z);
                }
            }
        } else {
            job jobVar = (job) view;
            if (i3 == 6) {
                jobVar.setFixedSize(0);
                jobVar.setText(ig4Var.d);
                return;
            }
            jobVar.setFixedSize(12);
            jobVar.setText("");
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View jobVar;
        eg4 eg4Var = this.d;
        if (i == 8) {
            jobVar = new ag4(eg4Var.getContext());
            asb.h(brb.h5, null, jobVar);
        } else if (i == 7) {
            cg4 cg4Var = new cg4(this, eg4Var.getContext(), eg4Var.a, eg4Var.T1.a);
            asb.h(brb.h5, null, cg4Var);
            jobVar = cg4Var;
        } else if (i != 6 && i != 3) {
            jobVar = new zd(eg4Var, eg4Var.getContext());
        } else {
            jobVar = new job(eg4Var.getContext());
            asb.h(brb.a7, null, jobVar);
        }
        return new xa9(jobVar);
    }
}

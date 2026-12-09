package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class li4 extends oa {
    public final mi4 d;

    public li4(mi4 mi4Var) {
        this.d = mi4Var;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i != 8 && i != 7) {
            return false;
        }
        return true;
    }

    public final mf9 F() {
        return this.d.j1.getAdapter();
    }

    @Override
    public final int b() {
        return this.d.V1.size();
    }

    @Override
    public final int d(int i) {
        return ((qi4) this.d.V1.get(i)).a;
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
    public final void m(int i, int i2) {
        F().m(i + 1, i2);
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
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        int i2;
        int i3 = ig9Var.f;
        View view = ig9Var.a;
        ArrayList arrayList = this.d.V1;
        qi4 qi4Var = (qi4) arrayList.get(i);
        int i4 = i + 1;
        if (i4 < arrayList.size() && (i2 = ((qi4) arrayList.get(i4)).a) != 3 && i2 != 6) {
            z = true;
        } else {
            z = false;
        }
        if (i3 == 7) {
            ((ti4) view).e(qi4Var.m, z);
        } else if (i3 != 6 && i3 != 3) {
            if (i3 != 0 && i3 == 8) {
                hi4 hi4Var = (hi4) view;
                hi4Var.a.setText(kh6.M0(2131751672, null));
                if (hi4Var.c != z) {
                    hi4Var.c = z;
                    hi4Var.setWillNotDraw(!z);
                }
            }
        } else {
            wtb wtbVar = (wtb) view;
            if (i3 == 6) {
                wtbVar.setFixedSize(0);
                wtbVar.setText(qi4Var.d);
                return;
            }
            wtbVar.setFixedSize(12);
            wtbVar.setText("");
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View wtbVar;
        mi4 mi4Var = this.d;
        if (i == 8) {
            wtbVar = new hi4(mi4Var.getContext());
            lxb.h(nwb.h5, null, wtbVar);
        } else if (i == 7) {
            ki4 ki4Var = new ki4(this, mi4Var.getContext(), mi4Var.a, mi4Var.P1.a);
            lxb.h(nwb.h5, null, ki4Var);
            wtbVar = ki4Var;
        } else if (i != 6 && i != 3) {
            wtbVar = new kd(mi4Var, mi4Var.getContext());
        } else {
            wtbVar = new wtb(mi4Var.getContext());
            lxb.h(nwb.a7, null, wtbVar);
        }
        return new ig9(wtbVar);
    }
}

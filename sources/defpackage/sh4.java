package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class sh4 extends la {
    public final th4 d;

    public sh4(th4 th4Var) {
        this.d = th4Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i != 8 && i != 7) {
            return false;
        }
        return true;
    }

    public final sc9 F() {
        return this.d.j1.getAdapter();
    }

    @Override
    public final int b() {
        return this.d.V1.size();
    }

    @Override
    public final int d(int i) {
        return ((xh4) this.d.V1.get(i)).a;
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
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        int i2;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        ArrayList arrayList = this.d.V1;
        xh4 xh4Var = (xh4) arrayList.get(i);
        int i4 = i + 1;
        if (i4 < arrayList.size() && (i2 = ((xh4) arrayList.get(i4)).a) != 3 && i2 != 6) {
            z = true;
        } else {
            z = false;
        }
        if (i3 == 7) {
            ((bi4) view).e(xh4Var.m, z);
        } else if (i3 != 6 && i3 != 3) {
            if (i3 != 0 && i3 == 8) {
                oh4 oh4Var = (oh4) view;
                oh4Var.a.setText(qf6.M0(2131751671, null));
                if (oh4Var.c != z) {
                    oh4Var.c = z;
                    oh4Var.setWillNotDraw(!z);
                }
            }
        } else {
            grb grbVar = (grb) view;
            if (i3 == 6) {
                grbVar.setFixedSize(0);
                grbVar.setText(xh4Var.d);
                return;
            }
            grbVar.setFixedSize(12);
            grbVar.setText("");
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View grbVar;
        th4 th4Var = this.d;
        if (i == 8) {
            grbVar = new oh4(th4Var.getContext());
            uub.h(wtb.h5, null, grbVar);
        } else if (i == 7) {
            rh4 rh4Var = new rh4(this, th4Var.getContext(), th4Var.a, th4Var.P1.a);
            uub.h(wtb.h5, null, rh4Var);
            grbVar = rh4Var;
        } else if (i != 6 && i != 3) {
            grbVar = new hd(th4Var, th4Var.getContext());
        } else {
            grbVar = new grb(th4Var.getContext());
            uub.h(wtb.a7, null, grbVar);
        }
        return new pd9(grbVar);
    }
}

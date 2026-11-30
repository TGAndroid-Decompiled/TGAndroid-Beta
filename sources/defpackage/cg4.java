package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class cg4 extends la {
    public final dg4 d;

    public cg4(dg4 dg4Var) {
        this.d = dg4Var;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i != 8 && i != 7) {
            return false;
        }
        return true;
    }

    public final xa9 F() {
        return this.d.n1.getAdapter();
    }

    @Override
    public final int b() {
        return this.d.Z1.size();
    }

    @Override
    public final int d(int i) {
        return ((hg4) this.d.Z1.get(i)).a;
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
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        int i2;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        ArrayList arrayList = this.d.Z1;
        hg4 hg4Var = (hg4) arrayList.get(i);
        int i4 = i + 1;
        if (i4 < arrayList.size() && (i2 = ((hg4) arrayList.get(i4)).a) != 3 && i2 != 6) {
            z = true;
        } else {
            z = false;
        }
        if (i3 == 7) {
            ((kg4) view).e(hg4Var.m, z);
        } else if (i3 != 6 && i3 != 3) {
            if (i3 != 0 && i3 == 8) {
                zf4 zf4Var = (zf4) view;
                zf4Var.a.setText(xd6.M0(2131751671, null));
                if (zf4Var.c != z) {
                    zf4Var.c = z;
                    zf4Var.setWillNotDraw(!z);
                }
            }
        } else {
            fpb fpbVar = (fpb) view;
            if (i3 == 6) {
                fpbVar.setFixedSize(0);
                fpbVar.setText(hg4Var.d);
                return;
            }
            fpbVar.setFixedSize(12);
            fpbVar.setText("");
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View fpbVar;
        dg4 dg4Var = this.d;
        if (i == 8) {
            fpbVar = new zf4(dg4Var.getContext());
            vsb.h(xrb.h5, null, fpbVar);
        } else if (i == 7) {
            bg4 bg4Var = new bg4(this, dg4Var.getContext(), dg4Var.a, dg4Var.T1.a);
            vsb.h(xrb.h5, null, bg4Var);
            fpbVar = bg4Var;
        } else if (i != 6 && i != 3) {
            fpbVar = new zc(dg4Var, dg4Var.getContext());
        } else {
            fpbVar = new fpb(dg4Var.getContext());
            vsb.h(xrb.a7, null, fpbVar);
        }
        return new ub9(fpbVar);
    }
}

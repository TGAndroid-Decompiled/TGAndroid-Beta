package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class vj4 extends ma {
    public final wj4 d;

    public vj4(wj4 wj4Var) {
        this.d = wj4Var;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i != 8 && i != 7) {
            return false;
        }
        return true;
    }

    public final gh9 F() {
        return this.d.m1.getAdapter();
    }

    @Override
    public final int b() {
        return this.d.Y1.size();
    }

    @Override
    public final int d(int i) {
        return ((ak4) this.d.Y1.get(i)).a;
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
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        int i2;
        int i3 = ci9Var.f;
        View view = ci9Var.a;
        ArrayList arrayList = this.d.Y1;
        ak4 ak4Var = (ak4) arrayList.get(i);
        int i4 = i + 1;
        if (i4 < arrayList.size() && (i2 = ((ak4) arrayList.get(i4)).a) != 3 && i2 != 6) {
            z = true;
        } else {
            z = false;
        }
        if (i3 == 7) {
            ((ck4) view).e(ak4Var.m, z);
        } else if (i3 != 6 && i3 != 3) {
            if (i3 != 0 && i3 == 8) {
                sj4 sj4Var = (sj4) view;
                sj4Var.a.setText(fj6.M0(2131751637, null));
                if (sj4Var.c != z) {
                    sj4Var.c = z;
                    sj4Var.setWillNotDraw(!z);
                }
            }
        } else {
            fje fjeVar = (fje) view;
            if (i3 == 6) {
                fjeVar.setFixedSize(0);
                fjeVar.setText(ak4Var.d);
                return;
            }
            fjeVar.setFixedSize(12);
            fjeVar.setText("");
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View fjeVar;
        wj4 wj4Var = this.d;
        if (i == 8) {
            fjeVar = new sj4(wj4Var.getContext());
            ane.h(yle.b5, null, fjeVar);
        } else if (i == 7) {
            uj4 uj4Var = new uj4(this, wj4Var.getContext(), wj4Var.a, wj4Var.S1.a);
            ane.h(yle.b5, null, uj4Var);
            fjeVar = uj4Var;
        } else if (i != 6 && i != 3) {
            fjeVar = new ie(wj4Var, wj4Var.getContext());
        } else {
            fjeVar = new fje(wj4Var.getContext());
            ane.h(yle.U6, null, fjeVar);
        }
        return new ci9(fjeVar);
    }
}

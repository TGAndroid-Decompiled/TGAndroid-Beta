package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class hi4 extends na {
    public final ii4 d;

    public hi4(ii4 ii4Var) {
        this.d = ii4Var;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i != 8 && i != 7) {
            return false;
        }
        return true;
    }

    public final ie9 F() {
        return this.d.j1.getAdapter();
    }

    @Override
    public final int b() {
        return this.d.V1.size();
    }

    @Override
    public final int d(int i) {
        return ((mi4) this.d.V1.get(i)).a;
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
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        int i2;
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        ArrayList arrayList = this.d.V1;
        mi4 mi4Var = (mi4) arrayList.get(i);
        int i4 = i + 1;
        if (i4 < arrayList.size() && (i2 = ((mi4) arrayList.get(i4)).a) != 3 && i2 != 6) {
            z = true;
        } else {
            z = false;
        }
        if (i3 == 7) {
            ((pi4) view).e(mi4Var.m, z);
        } else if (i3 != 6 && i3 != 3) {
            if (i3 != 0 && i3 == 8) {
                di4 di4Var = (di4) view;
                di4Var.a.setText(fg6.M0(2131751672, null));
                if (di4Var.c != z) {
                    di4Var.c = z;
                    di4Var.setWillNotDraw(!z);
                }
            }
        } else {
            atb atbVar = (atb) view;
            if (i3 == 6) {
                atbVar.setFixedSize(0);
                atbVar.setText(mi4Var.d);
                return;
            }
            atbVar.setFixedSize(12);
            atbVar.setText("");
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View atbVar;
        ii4 ii4Var = this.d;
        if (i == 8) {
            atbVar = new di4(ii4Var.getContext());
            qwb.h(svb.h5, null, atbVar);
        } else if (i == 7) {
            gi4 gi4Var = new gi4(this, ii4Var.getContext(), ii4Var.a, ii4Var.P1.a);
            qwb.h(svb.h5, null, gi4Var);
            atbVar = gi4Var;
        } else if (i != 6 && i != 3) {
            atbVar = new ld(ii4Var, ii4Var.getContext());
        } else {
            atbVar = new atb(ii4Var.getContext());
            qwb.h(svb.a7, null, atbVar);
        }
        return new ef9(atbVar);
    }
}

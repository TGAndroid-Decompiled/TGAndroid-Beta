package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class mn4 extends oa {
    public final nn4 d;

    public mn4(nn4 nn4Var) {
        this.d = nn4Var;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i != 8 && i != 7) {
            return false;
        }
        return true;
    }

    public final to9 F() {
        return this.d.m1.getAdapter();
    }

    @Override
    public final int b() {
        return this.d.Y1.size();
    }

    @Override
    public final int d(int i) {
        return ((rn4) this.d.Y1.get(i)).a;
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
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        int i2;
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        ArrayList arrayList = this.d.Y1;
        rn4 rn4Var = (rn4) arrayList.get(i);
        int i4 = i + 1;
        if (i4 < arrayList.size() && (i2 = ((rn4) arrayList.get(i4)).a) != 3 && i2 != 6) {
            z = true;
        } else {
            z = false;
        }
        if (i3 == 7) {
            ((tn4) view).e(rn4Var.m, z);
        } else if (i3 != 6 && i3 != 3) {
            if (i3 != 0 && i3 == 8) {
                in4 in4Var = (in4) view;
                in4Var.a.setText(qo6.M0(2131751637, null));
                if (in4Var.c != z) {
                    in4Var.c = z;
                    in4Var.setWillNotDraw(!z);
                }
            }
        } else {
            xod xodVar = (xod) view;
            if (i3 == 6) {
                xodVar.setFixedSize(0);
                xodVar.setText(rn4Var.d);
                return;
            }
            xodVar.setFixedSize(12);
            xodVar.setText("");
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View xodVar;
        nn4 nn4Var = this.d;
        if (i == 8) {
            xodVar = new in4(nn4Var.getContext());
            qsd.h(ord.b5, null, xodVar);
        } else if (i == 7) {
            ln4 ln4Var = new ln4(this, nn4Var.getContext(), nn4Var.a, nn4Var.S1.a);
            qsd.h(ord.b5, null, ln4Var);
            xodVar = ln4Var;
        } else if (i != 6 && i != 3) {
            xodVar = new me(nn4Var, nn4Var.getContext());
        } else {
            xodVar = new xod(nn4Var.getContext());
            qsd.h(ord.U6, null, xodVar);
        }
        return new pp9(xodVar);
    }
}

package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class rn4 extends oa {
    public final sn4 d;

    public rn4(sn4 sn4Var) {
        this.d = sn4Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i != 8 && i != 7) {
            return false;
        }
        return true;
    }

    public final zn9 F() {
        return this.d.m1.getAdapter();
    }

    @Override
    public final int b() {
        return this.d.Y1.size();
    }

    @Override
    public final int d(int i) {
        return ((wn4) this.d.Y1.get(i)).a;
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
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        int i2;
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        ArrayList arrayList = this.d.Y1;
        wn4 wn4Var = (wn4) arrayList.get(i);
        int i4 = i + 1;
        if (i4 < arrayList.size() && (i2 = ((wn4) arrayList.get(i4)).a) != 3 && i2 != 6) {
            z = true;
        } else {
            z = false;
        }
        if (i3 == 7) {
            ((yn4) view).e(wn4Var.m, z);
        } else if (i3 != 6 && i3 != 3) {
            if (i3 != 0 && i3 == 8) {
                nn4 nn4Var = (nn4) view;
                nn4Var.a.setText(uo6.M0(2131751637, null));
                if (nn4Var.c != z) {
                    nn4Var.c = z;
                    nn4Var.setWillNotDraw(!z);
                }
            }
        } else {
            m4c m4cVar = (m4c) view;
            if (i3 == 6) {
                m4cVar.setFixedSize(0);
                m4cVar.setText(wn4Var.d);
                return;
            }
            m4cVar.setFixedSize(12);
            m4cVar.setText("");
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View m4cVar;
        sn4 sn4Var = this.d;
        if (i == 8) {
            m4cVar = new nn4(sn4Var.getContext());
            f8c.h(d7c.b5, null, m4cVar);
        } else if (i == 7) {
            qn4 qn4Var = new qn4(this, sn4Var.getContext(), sn4Var.a, sn4Var.S1.a);
            f8c.h(d7c.b5, null, qn4Var);
            m4cVar = qn4Var;
        } else if (i != 6 && i != 3) {
            m4cVar = new me(sn4Var, sn4Var.getContext());
        } else {
            m4cVar = new m4c(sn4Var.getContext());
            f8c.h(d7c.U6, null, m4cVar);
        }
        return new vo9(m4cVar);
    }
}

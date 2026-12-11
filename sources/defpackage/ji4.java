package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ji4 extends na {
    public final ki4 d;

    public ji4(ki4 ki4Var) {
        this.d = ki4Var;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        if (i != 8 && i != 7) {
            return false;
        }
        return true;
    }

    public final df9 F() {
        return this.d.j1.getAdapter();
    }

    @Override
    public final int b() {
        return this.d.V1.size();
    }

    @Override
    public final int d(int i) {
        return ((oi4) this.d.V1.get(i)).a;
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
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        int i2;
        int i3 = zf9Var.f;
        View view = zf9Var.a;
        ArrayList arrayList = this.d.V1;
        oi4 oi4Var = (oi4) arrayList.get(i);
        int i4 = i + 1;
        if (i4 < arrayList.size() && (i2 = ((oi4) arrayList.get(i4)).a) != 3 && i2 != 6) {
            z = true;
        } else {
            z = false;
        }
        if (i3 == 7) {
            ((si4) view).e(oi4Var.m, z);
        } else if (i3 != 6 && i3 != 3) {
            if (i3 != 0 && i3 == 8) {
                gi4 gi4Var = (gi4) view;
                gi4Var.a.setText(jh6.M0(2131751673, null));
                if (gi4Var.c != z) {
                    gi4Var.c = z;
                    gi4Var.setWillNotDraw(!z);
                }
            }
        } else {
            rtb rtbVar = (rtb) view;
            if (i3 == 6) {
                rtbVar.setFixedSize(0);
                rtbVar.setText(oi4Var.d);
                return;
            }
            rtbVar.setFixedSize(12);
            rtbVar.setText("");
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View rtbVar;
        ki4 ki4Var = this.d;
        if (i == 8) {
            rtbVar = new gi4(ki4Var.getContext());
            hxb.h(jwb.h5, null, rtbVar);
        } else if (i == 7) {
            ii4 ii4Var = new ii4(this, ki4Var.getContext(), ki4Var.a, ki4Var.P1.a);
            hxb.h(jwb.h5, null, ii4Var);
            rtbVar = ii4Var;
        } else if (i != 6 && i != 3) {
            rtbVar = new jd(ki4Var, ki4Var.getContext());
        } else {
            rtbVar = new rtb(ki4Var.getContext());
            hxb.h(jwb.a7, null, rtbVar);
        }
        return new zf9(rtbVar);
    }
}

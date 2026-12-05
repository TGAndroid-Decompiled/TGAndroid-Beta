package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class di4 extends la {
    public final ei4 d;

    public di4(ei4 ei4Var) {
        this.d = ei4Var;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        if (i != 8 && i != 7) {
            return false;
        }
        return true;
    }

    public final yd9 F() {
        return this.d.j1.getAdapter();
    }

    @Override
    public final int b() {
        return this.d.V1.size();
    }

    @Override
    public final int d(int i) {
        return ((ii4) this.d.V1.get(i)).a;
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
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        int i2;
        int i3 = ue9Var.f;
        View view = ue9Var.a;
        ArrayList arrayList = this.d.V1;
        ii4 ii4Var = (ii4) arrayList.get(i);
        int i4 = i + 1;
        if (i4 < arrayList.size() && (i2 = ((ii4) arrayList.get(i4)).a) != 3 && i2 != 6) {
            z = true;
        } else {
            z = false;
        }
        if (i3 == 7) {
            ((li4) view).e(ii4Var.m, z);
        } else if (i3 != 6 && i3 != 3) {
            if (i3 != 0 && i3 == 8) {
                zh4 zh4Var = (zh4) view;
                zh4Var.a.setText(ag6.M0(2131751671, null));
                if (zh4Var.c != z) {
                    zh4Var.c = z;
                    zh4Var.setWillNotDraw(!z);
                }
            }
        } else {
            tsb tsbVar = (tsb) view;
            if (i3 == 6) {
                tsbVar.setFixedSize(0);
                tsbVar.setText(ii4Var.d);
                return;
            }
            tsbVar.setFixedSize(12);
            tsbVar.setText("");
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View tsbVar;
        ei4 ei4Var = this.d;
        if (i == 8) {
            tsbVar = new zh4(ei4Var.getContext());
            jwb.h(lvb.h5, null, tsbVar);
        } else if (i == 7) {
            ci4 ci4Var = new ci4(this, ei4Var.getContext(), ei4Var.a, ei4Var.P1.a);
            jwb.h(lvb.h5, null, ci4Var);
            tsbVar = ci4Var;
        } else if (i != 6 && i != 3) {
            tsbVar = new hd(ei4Var, ei4Var.getContext());
        } else {
            tsbVar = new tsb(ei4Var.getContext());
            jwb.h(lvb.a7, null, tsbVar);
        }
        return new ue9(tsbVar);
    }
}

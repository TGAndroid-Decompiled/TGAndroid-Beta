package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class cv3 extends mw5 {
    public boolean e;
    public final ev3 f;

    public cv3(ev3 ev3Var) {
        this.f = ev3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, ub9 ub9Var) {
        super.a(recyclerView, ub9Var);
        ub9Var.a.setPressed(false);
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ub9 ub9Var, ub9 ub9Var2) {
        boolean z;
        boolean z2 = false;
        if (ub9Var.f != ub9Var2.f) {
            return false;
        }
        int b = ub9Var.b();
        int b2 = ub9Var2.b();
        ev3 ev3Var = this.f;
        bv3 bv3Var = ev3Var.a;
        ev3 ev3Var2 = bv3Var.f;
        int i = ev3Var2.n;
        ArrayList arrayList = ev3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = ev3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, (Long) arrayList.get(i2));
            bv3Var.j(b, b2);
            df5 df5Var = (df5) ub9Var.a;
            if (b2 != ev3Var.r - 1) {
                z = true;
            } else {
                z = false;
            }
            df5Var.setDrawDivider(z);
            df5 df5Var2 = (df5) ub9Var2.a;
            if (b != ev3Var.r - 1) {
                z2 = true;
            }
            df5Var2.setDrawDivider(z2);
            this.e = true;
        }
        return true;
    }

    @Override
    public final void q(ub9 ub9Var, int i) {
        ev3 ev3Var = this.f;
        if (i != 0) {
            ev3Var.b.L0(false);
            ub9Var.a.setPressed(true);
        } else if (this.e) {
            dv3 dv3Var = ev3Var.f;
            if (dv3Var != null) {
                dv3Var.a();
            }
            this.e = false;
        }
    }
}

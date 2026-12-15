package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class sx3 extends y06 {
    public boolean e;
    public final ux3 f;

    public sx3(ux3 ux3Var) {
        this.f = ux3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, hh9 hh9Var) {
        super.a(recyclerView, hh9Var);
        hh9Var.a.setPressed(false);
    }

    @Override
    public final boolean o(RecyclerView recyclerView, hh9 hh9Var, hh9 hh9Var2) {
        boolean z;
        boolean z2 = false;
        if (hh9Var.f != hh9Var2.f) {
            return false;
        }
        int b = hh9Var.b();
        int b2 = hh9Var2.b();
        ux3 ux3Var = this.f;
        rx3 rx3Var = ux3Var.a;
        ux3 ux3Var2 = rx3Var.f;
        int i = ux3Var2.n;
        ArrayList arrayList = ux3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = ux3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, (Long) arrayList.get(i2));
            rx3Var.j(b, b2);
            mj5 mj5Var = (mj5) hh9Var.a;
            if (b2 != ux3Var.r - 1) {
                z = true;
            } else {
                z = false;
            }
            mj5Var.setDrawDivider(z);
            mj5 mj5Var2 = (mj5) hh9Var2.a;
            if (b != ux3Var.r - 1) {
                z2 = true;
            }
            mj5Var2.setDrawDivider(z2);
            this.e = true;
        }
        return true;
    }

    @Override
    public final void q(hh9 hh9Var, int i) {
        ux3 ux3Var = this.f;
        if (i != 0) {
            ux3Var.b.O0(false);
            hh9Var.a.setPressed(true);
        } else if (this.e) {
            tx3 tx3Var = ux3Var.f;
            if (tx3Var != null) {
                tx3Var.a();
            }
            this.e = false;
        }
    }
}

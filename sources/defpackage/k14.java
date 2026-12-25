package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class k14 extends g76 {
    public boolean e;
    public final m14 f;

    public k14(m14 m14Var) {
        this.f = m14Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, vo9 vo9Var) {
        super.a(recyclerView, vo9Var);
        vo9Var.a.setPressed(false);
    }

    @Override
    public final boolean o(RecyclerView recyclerView, vo9 vo9Var, vo9 vo9Var2) {
        boolean z;
        boolean z2 = false;
        if (vo9Var.f != vo9Var2.f) {
            return false;
        }
        int b = vo9Var.b();
        int b2 = vo9Var2.b();
        m14 m14Var = this.f;
        j14 j14Var = m14Var.a;
        m14 m14Var2 = j14Var.f;
        int i = m14Var2.n;
        ArrayList arrayList = m14Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = m14Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, (Long) arrayList.get(i2));
            j14Var.j(b, b2);
            ip5 ip5Var = (ip5) vo9Var.a;
            if (b2 != m14Var.r - 1) {
                z = true;
            } else {
                z = false;
            }
            ip5Var.setDrawDivider(z);
            ip5 ip5Var2 = (ip5) vo9Var2.a;
            if (b != m14Var.r - 1) {
                z2 = true;
            }
            ip5Var2.setDrawDivider(z2);
            this.e = true;
        }
        return true;
    }

    @Override
    public final void q(vo9 vo9Var, int i) {
        m14 m14Var = this.f;
        if (i != 0) {
            m14Var.b.P0(false);
            vo9Var.a.setPressed(true);
        } else if (this.e) {
            l14 l14Var = m14Var.f;
            if (l14Var != null) {
                l14Var.a();
            }
            this.e = false;
        }
    }
}

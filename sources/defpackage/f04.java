package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class f04 extends b66 {
    public boolean e;
    public final h04 f;

    public f04(h04 h04Var) {
        this.f = h04Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, co9 co9Var) {
        super.a(recyclerView, co9Var);
        co9Var.a.setPressed(false);
    }

    @Override
    public final boolean o(RecyclerView recyclerView, co9 co9Var, co9 co9Var2) {
        boolean z;
        boolean z2 = false;
        if (co9Var.f != co9Var2.f) {
            return false;
        }
        int b = co9Var.b();
        int b2 = co9Var2.b();
        h04 h04Var = this.f;
        e04 e04Var = h04Var.a;
        h04 h04Var2 = e04Var.f;
        int i = h04Var2.n;
        ArrayList arrayList = h04Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = h04Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, (Long) arrayList.get(i2));
            e04Var.j(b, b2);
            fo5 fo5Var = (fo5) co9Var.a;
            if (b2 != h04Var.r - 1) {
                z = true;
            } else {
                z = false;
            }
            fo5Var.setDrawDivider(z);
            fo5 fo5Var2 = (fo5) co9Var2.a;
            if (b != h04Var.r - 1) {
                z2 = true;
            }
            fo5Var2.setDrawDivider(z2);
            this.e = true;
        }
        return true;
    }

    @Override
    public final void q(co9 co9Var, int i) {
        h04 h04Var = this.f;
        if (i != 0) {
            h04Var.b.O0(false);
            co9Var.a.setPressed(true);
        } else if (this.e) {
            g04 g04Var = h04Var.f;
            if (g04Var != null) {
                g04Var.a();
            }
            this.e = false;
        }
    }
}

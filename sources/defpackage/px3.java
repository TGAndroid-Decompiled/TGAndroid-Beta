package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class px3 extends t06 {
    public boolean e;
    public final rx3 f;

    public px3(rx3 rx3Var) {
        this.f = rx3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, bh9 bh9Var) {
        super.a(recyclerView, bh9Var);
        bh9Var.a.setPressed(false);
    }

    @Override
    public final boolean o(RecyclerView recyclerView, bh9 bh9Var, bh9 bh9Var2) {
        boolean z;
        boolean z2 = false;
        if (bh9Var.f != bh9Var2.f) {
            return false;
        }
        int b = bh9Var.b();
        int b2 = bh9Var2.b();
        rx3 rx3Var = this.f;
        ox3 ox3Var = rx3Var.a;
        rx3 rx3Var2 = ox3Var.f;
        int i = rx3Var2.n;
        ArrayList arrayList = rx3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = rx3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, (Long) arrayList.get(i2));
            ox3Var.j(b, b2);
            hj5 hj5Var = (hj5) bh9Var.a;
            if (b2 != rx3Var.r - 1) {
                z = true;
            } else {
                z = false;
            }
            hj5Var.setDrawDivider(z);
            hj5 hj5Var2 = (hj5) bh9Var2.a;
            if (b != rx3Var.r - 1) {
                z2 = true;
            }
            hj5Var2.setDrawDivider(z2);
            this.e = true;
        }
        return true;
    }

    @Override
    public final void q(bh9 bh9Var, int i) {
        rx3 rx3Var = this.f;
        if (i != 0) {
            rx3Var.b.O0(false);
            bh9Var.a.setPressed(true);
        } else if (this.e) {
            qx3 qx3Var = rx3Var.f;
            if (qx3Var != null) {
                qx3Var.a();
            }
            this.e = false;
        }
    }
}

package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class tx3 extends j16 {
    public boolean e;
    public final vx3 f;

    public tx3(vx3 vx3Var) {
        this.f = vx3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, cj9 cj9Var) {
        super.a(recyclerView, cj9Var);
        cj9Var.a.setPressed(false);
    }

    @Override
    public final boolean o(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2) {
        boolean z;
        boolean z2 = false;
        if (cj9Var.f != cj9Var2.f) {
            return false;
        }
        int b = cj9Var.b();
        int b2 = cj9Var2.b();
        vx3 vx3Var = this.f;
        sx3 sx3Var = vx3Var.a;
        vx3 vx3Var2 = sx3Var.f;
        int i = vx3Var2.n;
        ArrayList arrayList = vx3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = vx3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, (Long) arrayList.get(i2));
            sx3Var.j(b, b2);
            xj5 xj5Var = (xj5) cj9Var.a;
            if (b2 != vx3Var.r - 1) {
                z = true;
            } else {
                z = false;
            }
            xj5Var.setDrawDivider(z);
            xj5 xj5Var2 = (xj5) cj9Var2.a;
            if (b != vx3Var.r - 1) {
                z2 = true;
            }
            xj5Var2.setDrawDivider(z2);
            this.e = true;
        }
        return true;
    }

    @Override
    public final void q(cj9 cj9Var, int i) {
        vx3 vx3Var = this.f;
        if (i != 0) {
            vx3Var.b.P0(false);
            cj9Var.a.setPressed(true);
        } else if (this.e) {
            ux3 ux3Var = vx3Var.f;
            if (ux3Var != null) {
                ux3Var.a();
            }
            this.e = false;
        }
    }
}

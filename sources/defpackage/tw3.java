package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class tw3 extends fy5 {
    public boolean e;
    public final vw3 f;

    public tw3(vw3 vw3Var) {
        this.f = vw3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, pd9 pd9Var) {
        super.a(recyclerView, pd9Var);
        pd9Var.a.setPressed(false);
    }

    @Override
    public final boolean o(RecyclerView recyclerView, pd9 pd9Var, pd9 pd9Var2) {
        boolean z;
        boolean z2 = false;
        if (pd9Var.f != pd9Var2.f) {
            return false;
        }
        int b = pd9Var.b();
        int b2 = pd9Var2.b();
        vw3 vw3Var = this.f;
        sw3 sw3Var = vw3Var.a;
        vw3 vw3Var2 = sw3Var.f;
        int i = vw3Var2.n;
        ArrayList arrayList = vw3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = vw3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, (Long) arrayList.get(i2));
            sw3Var.j(b, b2);
            vg5 vg5Var = (vg5) pd9Var.a;
            if (b2 != vw3Var.r - 1) {
                z = true;
            } else {
                z = false;
            }
            vg5Var.setDrawDivider(z);
            vg5 vg5Var2 = (vg5) pd9Var2.a;
            if (b != vw3Var.r - 1) {
                z2 = true;
            }
            vg5Var2.setDrawDivider(z2);
            this.e = true;
        }
        return true;
    }

    @Override
    public final void q(pd9 pd9Var, int i) {
        vw3 vw3Var = this.f;
        if (i != 0) {
            vw3Var.b.M0(false);
            pd9Var.a.setPressed(true);
        } else if (this.e) {
            uw3 uw3Var = vw3Var.f;
            if (uw3Var != null) {
                uw3Var.a();
            }
            this.e = false;
        }
    }
}

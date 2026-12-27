package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class h14 extends b76 {
    public boolean e;
    public final j14 f;

    public h14(j14 j14Var) {
        this.f = j14Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, pp9 pp9Var) {
        super.a(recyclerView, pp9Var);
        pp9Var.a.setPressed(false);
    }

    @Override
    public final boolean o(RecyclerView recyclerView, pp9 pp9Var, pp9 pp9Var2) {
        boolean z;
        boolean z2 = false;
        if (pp9Var.f != pp9Var2.f) {
            return false;
        }
        int b = pp9Var.b();
        int b2 = pp9Var2.b();
        j14 j14Var = this.f;
        g14 g14Var = j14Var.a;
        j14 j14Var2 = g14Var.f;
        int i = j14Var2.n;
        ArrayList arrayList = j14Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = j14Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, (Long) arrayList.get(i2));
            g14Var.j(b, b2);
            dp5 dp5Var = (dp5) pp9Var.a;
            if (b2 != j14Var.r - 1) {
                z = true;
            } else {
                z = false;
            }
            dp5Var.setDrawDivider(z);
            dp5 dp5Var2 = (dp5) pp9Var2.a;
            if (b != j14Var.r - 1) {
                z2 = true;
            }
            dp5Var2.setDrawDivider(z2);
            this.e = true;
        }
        return true;
    }

    @Override
    public final void q(pp9 pp9Var, int i) {
        j14 j14Var = this.f;
        if (i != 0) {
            j14Var.b.P0(false);
            pp9Var.a.setPressed(true);
        } else if (this.e) {
            i14 i14Var = j14Var.f;
            if (i14Var != null) {
                i14Var.a();
            }
            this.e = false;
        }
    }
}

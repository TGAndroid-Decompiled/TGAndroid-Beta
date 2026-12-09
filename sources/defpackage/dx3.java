package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class dx3 extends zz5 {
    public boolean e;
    public final fx3 f;

    public dx3(fx3 fx3Var) {
        this.f = fx3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, ig9 ig9Var) {
        super.a(recyclerView, ig9Var);
        ig9Var.a.setPressed(false);
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ig9 ig9Var, ig9 ig9Var2) {
        boolean z;
        boolean z2 = false;
        if (ig9Var.f != ig9Var2.f) {
            return false;
        }
        int b = ig9Var.b();
        int b2 = ig9Var2.b();
        fx3 fx3Var = this.f;
        cx3 cx3Var = fx3Var.a;
        fx3 fx3Var2 = cx3Var.f;
        int i = fx3Var2.n;
        ArrayList arrayList = fx3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = fx3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, (Long) arrayList.get(i2));
            cx3Var.j(b, b2);
            ni5 ni5Var = (ni5) ig9Var.a;
            if (b2 != fx3Var.r - 1) {
                z = true;
            } else {
                z = false;
            }
            ni5Var.setDrawDivider(z);
            ni5 ni5Var2 = (ni5) ig9Var2.a;
            if (b != fx3Var.r - 1) {
                z2 = true;
            }
            ni5Var2.setDrawDivider(z2);
            this.e = true;
        }
        return true;
    }

    @Override
    public final void q(ig9 ig9Var, int i) {
        fx3 fx3Var = this.f;
        if (i != 0) {
            fx3Var.b.N0(false);
            ig9Var.a.setPressed(true);
        } else if (this.e) {
            ex3 ex3Var = fx3Var.f;
            if (ex3Var != null) {
                ex3Var.a();
            }
            this.e = false;
        }
    }
}

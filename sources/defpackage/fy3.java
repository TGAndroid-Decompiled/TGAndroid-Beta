package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class fy3 extends j16 {
    public boolean e;
    public final hy3 f;

    public fy3(hy3 hy3Var) {
        this.f = hy3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, kg9 kg9Var) {
        super.a(recyclerView, kg9Var);
        kg9Var.a.setPressed(false);
    }

    @Override
    public final boolean o(RecyclerView recyclerView, kg9 kg9Var, kg9 kg9Var2) {
        boolean z;
        boolean z2 = false;
        if (kg9Var.f != kg9Var2.f) {
            return false;
        }
        int b = kg9Var.b();
        int b2 = kg9Var2.b();
        hy3 hy3Var = this.f;
        r82 r82Var = hy3Var.a;
        hy3 hy3Var2 = (hy3) r82Var.h;
        int i = hy3Var2.n;
        ArrayList arrayList = hy3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = hy3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, (Long) arrayList.get(i2));
            r82Var.j(b, b2);
            qj5 qj5Var = (qj5) kg9Var.a;
            if (b2 != hy3Var.r - 1) {
                z = true;
            } else {
                z = false;
            }
            qj5Var.setDrawDivider(z);
            qj5 qj5Var2 = (qj5) kg9Var2.a;
            if (b != hy3Var.r - 1) {
                z2 = true;
            }
            qj5Var2.setDrawDivider(z2);
            this.e = true;
        }
        return true;
    }

    @Override
    public final void q(kg9 kg9Var, int i) {
        hy3 hy3Var = this.f;
        if (i != 0) {
            hy3Var.b.P0(false);
            kg9Var.a.setPressed(true);
        } else if (this.e) {
            gy3 gy3Var = hy3Var.f;
            if (gy3Var != null) {
                gy3Var.a();
            }
            this.e = false;
        }
    }
}

package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class gy3 extends k16 {
    public boolean e;
    public final iy3 f;

    public gy3(iy3 iy3Var) {
        this.f = iy3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, ci9 ci9Var) {
        super.a(recyclerView, ci9Var);
        ci9Var.a.setPressed(false);
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ci9 ci9Var, ci9 ci9Var2) {
        boolean z;
        boolean z2 = false;
        if (ci9Var.f != ci9Var2.f) {
            return false;
        }
        int b = ci9Var.b();
        int b2 = ci9Var2.b();
        iy3 iy3Var = this.f;
        s82 s82Var = iy3Var.a;
        iy3 iy3Var2 = (iy3) s82Var.h;
        int i = iy3Var2.n;
        ArrayList arrayList = iy3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = iy3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, (Long) arrayList.get(i2));
            s82Var.j(b, b2);
            sj5 sj5Var = (sj5) ci9Var.a;
            if (b2 != iy3Var.r - 1) {
                z = true;
            } else {
                z = false;
            }
            sj5Var.setDrawDivider(z);
            sj5 sj5Var2 = (sj5) ci9Var2.a;
            if (b != iy3Var.r - 1) {
                z2 = true;
            }
            sj5Var2.setDrawDivider(z2);
            this.e = true;
        }
        return true;
    }

    @Override
    public final void q(ci9 ci9Var, int i) {
        iy3 iy3Var = this.f;
        if (i != 0) {
            iy3Var.b.P0(false);
            ci9Var.a.setPressed(true);
        } else if (this.e) {
            hy3 hy3Var = iy3Var.f;
            if (hy3Var != null) {
                hy3Var.a();
            }
            this.e = false;
        }
    }
}

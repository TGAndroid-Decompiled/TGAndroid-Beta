package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class bx3 extends xz5 {
    public boolean e;
    public final dx3 f;

    public bx3(dx3 dx3Var) {
        this.f = dx3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, zf9 zf9Var) {
        super.a(recyclerView, zf9Var);
        zf9Var.a.setPressed(false);
    }

    @Override
    public final boolean o(RecyclerView recyclerView, zf9 zf9Var, zf9 zf9Var2) {
        boolean z;
        boolean z2 = false;
        if (zf9Var.f != zf9Var2.f) {
            return false;
        }
        int b = zf9Var.b();
        int b2 = zf9Var2.b();
        dx3 dx3Var = this.f;
        ax3 ax3Var = dx3Var.a;
        dx3 dx3Var2 = ax3Var.f;
        int i = dx3Var2.n;
        ArrayList arrayList = dx3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = dx3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, (Long) arrayList.get(i2));
            ax3Var.j(b, b2);
            mi5 mi5Var = (mi5) zf9Var.a;
            if (b2 != dx3Var.r - 1) {
                z = true;
            } else {
                z = false;
            }
            mi5Var.setDrawDivider(z);
            mi5 mi5Var2 = (mi5) zf9Var2.a;
            if (b != dx3Var.r - 1) {
                z2 = true;
            }
            mi5Var2.setDrawDivider(z2);
            this.e = true;
        }
        return true;
    }

    @Override
    public final void q(zf9 zf9Var, int i) {
        dx3 dx3Var = this.f;
        if (i != 0) {
            dx3Var.b.N0(false);
            zf9Var.a.setPressed(true);
        } else if (this.e) {
            cx3 cx3Var = dx3Var.f;
            if (cx3Var != null) {
                cx3Var.a();
            }
            this.e = false;
        }
    }
}

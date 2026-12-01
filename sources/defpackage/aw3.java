package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class aw3 extends lx5 {
    public boolean e;
    public final cw3 f;

    public aw3(cw3 cw3Var) {
        this.f = cw3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, yc9 yc9Var) {
        super.a(recyclerView, yc9Var);
        yc9Var.a.setPressed(false);
    }

    @Override
    public final boolean o(RecyclerView recyclerView, yc9 yc9Var, yc9 yc9Var2) {
        boolean z;
        boolean z2 = false;
        if (yc9Var.f != yc9Var2.f) {
            return false;
        }
        int b = yc9Var.b();
        int b2 = yc9Var2.b();
        cw3 cw3Var = this.f;
        zv3 zv3Var = cw3Var.a;
        cw3 cw3Var2 = zv3Var.f;
        int i = cw3Var2.n;
        ArrayList arrayList = cw3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = cw3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, (Long) arrayList.get(i2));
            zv3Var.j(b, b2);
            bg5 bg5Var = (bg5) yc9Var.a;
            if (b2 != cw3Var.r - 1) {
                z = true;
            } else {
                z = false;
            }
            bg5Var.setDrawDivider(z);
            bg5 bg5Var2 = (bg5) yc9Var2.a;
            if (b != cw3Var.r - 1) {
                z2 = true;
            }
            bg5Var2.setDrawDivider(z2);
            this.e = true;
        }
        return true;
    }

    @Override
    public final void q(yc9 yc9Var, int i) {
        cw3 cw3Var = this.f;
        if (i != 0) {
            cw3Var.b.M0(false);
            yc9Var.a.setPressed(true);
        } else if (this.e) {
            bw3 bw3Var = cw3Var.f;
            if (bw3Var != null) {
                bw3Var.a();
            }
            this.e = false;
        }
    }
}

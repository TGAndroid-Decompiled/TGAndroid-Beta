package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class pw3 extends zx5 {
    public boolean e;
    public final rw3 f;

    public pw3(rw3 rw3Var) {
        this.f = rw3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, rc9 rc9Var) {
        super.a(recyclerView, rc9Var);
        rc9Var.a.setPressed(false);
    }

    @Override
    public final boolean o(RecyclerView recyclerView, rc9 rc9Var, rc9 rc9Var2) {
        boolean z;
        boolean z2 = false;
        if (rc9Var.f != rc9Var2.f) {
            return false;
        }
        int b = rc9Var.b();
        int b2 = rc9Var2.b();
        rw3 rw3Var = this.f;
        l72 l72Var = rw3Var.a;
        rw3 rw3Var2 = (rw3) l72Var.h;
        int i = rw3Var2.n;
        ArrayList arrayList = rw3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = rw3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, (Long) arrayList.get(i2));
            l72Var.j(b, b2);
            tg5 tg5Var = (tg5) rc9Var.a;
            if (b2 != rw3Var.r - 1) {
                z = true;
            } else {
                z = false;
            }
            tg5Var.setDrawDivider(z);
            tg5 tg5Var2 = (tg5) rc9Var2.a;
            if (b != rw3Var.r - 1) {
                z2 = true;
            }
            tg5Var2.setDrawDivider(z2);
            this.e = true;
        }
        return true;
    }

    @Override
    public final void q(rc9 rc9Var, int i) {
        rw3 rw3Var = this.f;
        if (i != 0) {
            rw3Var.b.P0(false);
            rc9Var.a.setPressed(true);
        } else if (this.e) {
            qw3 qw3Var = rw3Var.f;
            if (qw3Var != null) {
                qw3Var.a();
            }
            this.e = false;
        }
    }
}

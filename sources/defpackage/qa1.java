package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class qa1 extends ag9 {
    public boolean a;
    public final za1 b;

    public qa1(za1 za1Var) {
        this.b = za1Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int abs;
        za1 za1Var = this.b;
        ArrayList arrayList = za1Var.x;
        int K0 = za1Var.b.K0();
        boolean z = false;
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(za1Var.b.M0() - K0) + 1;
        }
        if (abs > 0) {
            int size = za1Var.c.j3.H.size();
            if (!za1Var.I && !za1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                nm.h3(new z11(this, (wa1) h50.g(1, arrayList), (byte) 9));
            }
        }
        if (i2 != 0 && this.a) {
            qu4 qu4Var = za1Var.f;
            if (i2 < 0) {
                z = true;
            }
            qu4Var.e(z, true);
        }
        this.a = true;
    }
}

package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ia1 extends si9 {
    public boolean a;
    public final ta1 b;

    public ia1(ta1 ta1Var) {
        this.b = ta1Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int abs;
        ta1 ta1Var = this.b;
        ArrayList arrayList = ta1Var.x;
        int K0 = ta1Var.b.K0();
        boolean z = false;
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(ta1Var.b.M0() - K0) + 1;
        }
        if (abs > 0) {
            int size = ta1Var.c.g3.E.size();
            if (!ta1Var.F && !ta1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                bm.g3(new f41(this, (qa1) o40.h(1, arrayList), (byte) 7));
            }
        }
        if (i2 != 0 && this.a) {
            wt4 wt4Var = ta1Var.f;
            if (i2 < 0) {
                z = true;
            }
            wt4Var.e(z, true);
        }
        this.a = true;
    }
}

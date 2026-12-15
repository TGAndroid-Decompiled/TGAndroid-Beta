package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class la1 extends vg9 {
    public boolean a;
    public final wa1 b;

    public la1(wa1 wa1Var) {
        this.b = wa1Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int abs;
        wa1 wa1Var = this.b;
        ArrayList arrayList = wa1Var.x;
        int K0 = wa1Var.b.K0();
        boolean z = false;
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(wa1Var.b.M0() - K0) + 1;
        }
        if (abs > 0) {
            int size = wa1Var.c.h3.E.size();
            if (!wa1Var.F && !wa1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                bm.f3(new i41(this, (ta1) o40.h(1, arrayList), (byte) 7));
            }
        }
        if (i2 != 0 && this.a) {
            wt4 wt4Var = wa1Var.f;
            if (i2 < 0) {
                z = true;
            }
            wt4Var.e(z, true);
        }
        this.a = true;
    }
}

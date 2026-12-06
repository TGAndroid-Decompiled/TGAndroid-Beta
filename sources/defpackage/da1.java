package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class da1 extends ue9 {
    public boolean a;
    public final oa1 b;

    public da1(oa1 oa1Var) {
        this.b = oa1Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int abs;
        oa1 oa1Var = this.b;
        ArrayList arrayList = oa1Var.x;
        int K0 = oa1Var.b.K0();
        boolean z = false;
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(oa1Var.b.M0() - K0) + 1;
        }
        if (abs > 0) {
            int size = oa1Var.c.h3.E.size();
            if (!oa1Var.F && !oa1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                ul.e3(new d41(this, (la1) f10.g(1, arrayList), (byte) 6));
            }
        }
        if (i2 != 0 && this.a) {
            ct4 ct4Var = oa1Var.f;
            if (i2 < 0) {
                z = true;
            }
            ct4Var.e(z, true);
        }
        this.a = true;
    }
}

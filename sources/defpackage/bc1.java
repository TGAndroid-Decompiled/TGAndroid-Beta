package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class bc1 extends lp9 {
    public boolean a;
    public final mc1 b;

    public bc1(mc1 mc1Var) {
        this.b = mc1Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int abs;
        mc1 mc1Var = this.b;
        ArrayList arrayList = mc1Var.x;
        int K0 = mc1Var.b.K0();
        boolean z = false;
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(mc1Var.b.M0() - K0) + 1;
        }
        if (abs > 0) {
            int size = mc1Var.c.j3.H.size();
            if (!mc1Var.I && !mc1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                cn.g3(new h31(this, (jc1) y50.g(1, arrayList), (byte) 9));
            }
        }
        if (i2 != 0 && this.a) {
            wy4 wy4Var = mc1Var.f;
            if (i2 < 0) {
                z = true;
            }
            wy4Var.e(z, true);
        }
        this.a = true;
    }
}

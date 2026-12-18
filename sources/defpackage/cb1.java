package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class cb1 extends sn9 {
    public boolean a;
    public final nb1 b;

    public cb1(nb1 nb1Var) {
        this.b = nb1Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int abs;
        nb1 nb1Var = this.b;
        ArrayList arrayList = nb1Var.x;
        int K0 = nb1Var.b.K0();
        boolean z = false;
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(nb1Var.b.M0() - K0) + 1;
        }
        if (abs > 0) {
            int size = nb1Var.c.k3.H.size();
            if (!nb1Var.I && !nb1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                cm.f3(new m21(this, (kb1) y40.g(1, arrayList), (byte) 8));
            }
        }
        if (i2 != 0 && this.a) {
            sx4 sx4Var = nb1Var.f;
            if (i2 < 0) {
                z = true;
            }
            sx4Var.e(z, true);
        }
        this.a = true;
    }
}

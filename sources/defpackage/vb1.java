package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class vb1 extends fp9 {
    public boolean a;
    public final gc1 b;

    public vb1(gc1 gc1Var) {
        this.b = gc1Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int abs;
        gc1 gc1Var = this.b;
        ArrayList arrayList = gc1Var.x;
        int K0 = gc1Var.b.K0();
        boolean z = false;
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(gc1Var.b.M0() - K0) + 1;
        }
        if (abs > 0) {
            int size = gc1Var.c.j3.H.size();
            if (!gc1Var.I && !gc1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                an.h3(new b31(this, (dc1) w50.g(1, arrayList), (byte) 9));
            }
        }
        if (i2 != 0 && this.a) {
            qy4 qy4Var = gc1Var.f;
            if (i2 < 0) {
                z = true;
            }
            qy4Var.e(z, true);
        }
        this.a = true;
    }
}

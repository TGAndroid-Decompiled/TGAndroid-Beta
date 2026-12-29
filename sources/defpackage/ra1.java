package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ra1 extends sh9 {
    public boolean a;
    public final ab1 b;

    public ra1(ab1 ab1Var) {
        this.b = ab1Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int abs;
        ab1 ab1Var = this.b;
        ArrayList arrayList = ab1Var.x;
        int K0 = ab1Var.b.K0();
        boolean z = false;
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(ab1Var.b.M0() - K0) + 1;
        }
        if (abs > 0) {
            int size = ab1Var.c.j3.H.size();
            if (!ab1Var.I && !ab1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                nm.h3(new a21(this, (xa1) h50.g(1, arrayList), (byte) 9));
            }
        }
        if (i2 != 0 && this.a) {
            ru4 ru4Var = ab1Var.f;
            if (i2 < 0) {
                z = true;
            }
            ru4Var.e(z, true);
        }
        this.a = true;
    }
}

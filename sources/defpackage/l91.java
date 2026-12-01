package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class l91 extends pc9 {
    public boolean a;
    public final w91 b;

    public l91(w91 w91Var) {
        this.b = w91Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int abs;
        w91 w91Var = this.b;
        ArrayList arrayList = w91Var.x;
        int K0 = w91Var.b.K0();
        boolean z = false;
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(w91Var.b.M0() - K0) + 1;
        }
        if (abs > 0) {
            int size = w91Var.c.g3.E.size();
            if (!w91Var.F && !w91Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                gl.d3(new l31(this, (t91) m00.g(1, arrayList), (byte) 6));
            }
        }
        if (i2 != 0 && this.a) {
            xr4 xr4Var = w91Var.f;
            if (i2 < 0) {
                z = true;
            }
            xr4Var.e(z, true);
        }
        this.a = true;
    }
}

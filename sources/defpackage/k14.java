package defpackage;

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class k14 implements Runnable {
    public final byte a;
    public final s44 b;

    public k14(s44 s44Var, byte b) {
        this.a = b;
        this.b = s44Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s44 s44Var = this.b;
        switch (b) {
            case 0:
                s44Var.Y(false);
                s44Var.B();
                return;
            case 1:
                c34 c34Var = s44Var.S;
                if (c34Var != null) {
                    c34Var.F(true);
                    return;
                }
                return;
            case 2:
                t34 t34Var = s44Var.u1;
                if (t34Var != null) {
                    t34Var.s(s44Var.S.h);
                    return;
                }
                return;
            case 3:
                ArrayList<g34> emojipacks = s44Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = s44Var.S.s;
                        char[] cArr = nz3.a;
                        int i2 = sparseIntArray.get(i + 8);
                        s44Var.Q.G0();
                        s44Var.V(i2);
                        s44Var.E(i2, pl.M(-9.0f));
                        s44Var.j(0, null);
                    }
                }
                return;
            case 4:
                t34 t34Var2 = s44Var.u1;
                if (t34Var2 != null) {
                    t34Var2.p();
                    return;
                }
                return;
            default:
                s44Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ygc.h(s44Var.d1).e());
                s44Var.Z1.presentFragment(new cw1(bundle));
                return;
        }
    }
}

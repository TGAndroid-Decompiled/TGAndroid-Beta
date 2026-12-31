package defpackage;

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class h14 implements Runnable {
    public final byte a;
    public final w34 b;

    public h14(w34 w34Var, byte b) {
        this.a = b;
        this.b = w34Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w34 w34Var = this.b;
        switch (b) {
            case 0:
                l24 l24Var = w34Var.V;
                if (l24Var != null) {
                    l24Var.F(true);
                    return;
                }
                return;
            case 1:
                a34 a34Var = w34Var.x1;
                if (a34Var != null) {
                    a34Var.q(w34Var.V.h);
                    return;
                }
                return;
            case 2:
                w34Var.X(false);
                w34Var.B();
                return;
            case 3:
                ArrayList<o24> emojipacks = w34Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = w34Var.V.s;
                        char[] cArr = pz3.a;
                        int i2 = sparseIntArray.get(i + 8);
                        w34Var.T.I0();
                        w34Var.U(i2);
                        w34Var.D(i2, pm.M(-9.0f));
                        w34Var.j(0, null);
                    }
                }
                return;
            case 4:
                a34 a34Var2 = w34Var.x1;
                if (a34Var2 != null) {
                    a34Var2.o();
                    return;
                }
                return;
            default:
                w34Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", zhf.h(w34Var.g1).e());
                w34Var.c2.presentFragment(new wu1(bundle));
                return;
        }
    }
}

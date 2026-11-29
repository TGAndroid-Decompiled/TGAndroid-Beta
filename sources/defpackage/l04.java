package defpackage;

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class l04 implements Runnable {
    public final byte a;
    public final t34 b;

    public l04(t34 t34Var, byte b) {
        this.a = b;
        this.b = t34Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t34 t34Var = this.b;
        switch (b) {
            case 0:
                t34Var.Y(false);
                t34Var.C();
                return;
            case 1:
                d24 d24Var = t34Var.S;
                if (d24Var != null) {
                    d24Var.F(true);
                    return;
                }
                return;
            case 2:
                u24 u24Var = t34Var.u1;
                if (u24Var != null) {
                    u24Var.s(t34Var.S.h);
                    return;
                }
                return;
            case 3:
                ArrayList<h24> emojipacks = t34Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = t34Var.S.s;
                        char[] cArr = py3.a;
                        int i2 = sparseIntArray.get(i + 8);
                        t34Var.Q.E0();
                        t34Var.U(i2);
                        t34Var.E(i2, hm.L(-9.0f));
                        t34Var.j(0, null);
                    }
                }
                return;
            case 4:
                u24 u24Var2 = t34Var.u1;
                if (u24Var2 != null) {
                    u24Var2.p();
                    return;
                }
                return;
            default:
                t34Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", aec.h(t34Var.d1).e());
                t34Var.Z1.presentFragment(new zv1(bundle));
                return;
        }
    }
}

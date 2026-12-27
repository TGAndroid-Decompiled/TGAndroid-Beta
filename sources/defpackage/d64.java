package defpackage;

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class d64 implements Runnable {
    public final byte a;
    public final j94 b;

    public d64(j94 j94Var, byte b) {
        this.a = b;
        this.b = j94Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j94 j94Var = this.b;
        switch (b) {
            case 0:
                j94Var.X(false);
                j94Var.B();
                return;
            case 1:
                u74 u74Var = j94Var.V;
                if (u74Var != null) {
                    u74Var.F(true);
                    return;
                }
                return;
            case 2:
                k84 k84Var = j94Var.x1;
                if (k84Var != null) {
                    k84Var.s(j94Var.V.h);
                    return;
                }
                return;
            case 3:
                ArrayList<x74> emojipacks = j94Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = j94Var.V.s;
                        char[] cArr = i44.a;
                        int i2 = sparseIntArray.get(i + 8);
                        j94Var.T.I0();
                        j94Var.U(i2);
                        j94Var.D(i2, an.M(-9.0f));
                        j94Var.j(0, null);
                    }
                }
                return;
            case 4:
                k84 k84Var2 = j94Var.x1;
                if (k84Var2 != null) {
                    k84Var2.p();
                    return;
                }
                return;
            default:
                j94Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", mfe.h(j94Var.g1).e());
                j94Var.c2.presentFragment(new rx1(bundle));
                return;
        }
    }
}

package defpackage;

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class r14 implements Runnable {
    public final byte a;
    public final y44 b;

    public r14(y44 y44Var, byte b) {
        this.a = b;
        this.b = y44Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y44 y44Var = this.b;
        switch (b) {
            case 0:
                y44Var.Y(false);
                y44Var.C();
                return;
            case 1:
                i34 i34Var = y44Var.S;
                if (i34Var != null) {
                    i34Var.F(true);
                    return;
                }
                return;
            case 2:
                z34 z34Var = y44Var.u1;
                if (z34Var != null) {
                    z34Var.s(y44Var.S.h);
                    return;
                }
                return;
            case 3:
                ArrayList<m34> emojipacks = y44Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = y44Var.S.s;
                        char[] cArr = uz3.a;
                        int i2 = sparseIntArray.get(i + 8);
                        y44Var.Q.G0();
                        y44Var.V(i2);
                        y44Var.E(i2, am.M(-9.0f));
                        y44Var.j(0, null);
                    }
                }
                return;
            case 4:
                z34 z34Var2 = y44Var.u1;
                if (z34Var2 != null) {
                    z34Var2.p();
                    return;
                }
                return;
            default:
                y44Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", djc.h(y44Var.d1).e());
                y44Var.Z1.presentFragment(new hw1(bundle));
                return;
        }
    }
}

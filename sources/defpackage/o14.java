package defpackage;

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class o14 implements Runnable {
    public final byte a;
    public final w44 b;

    public o14(w44 w44Var, byte b) {
        this.a = b;
        this.b = w44Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w44 w44Var = this.b;
        switch (b) {
            case 0:
                w44Var.Y(false);
                w44Var.C();
                return;
            case 1:
                g34 g34Var = w44Var.S;
                if (g34Var != null) {
                    g34Var.F(true);
                    return;
                }
                return;
            case 2:
                x34 x34Var = w44Var.u1;
                if (x34Var != null) {
                    x34Var.s(w44Var.S.h);
                    return;
                }
                return;
            case 3:
                ArrayList<k34> emojipacks = w44Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = w44Var.S.s;
                        char[] cArr = sz3.a;
                        int i2 = sparseIntArray.get(i + 8);
                        w44Var.Q.G0();
                        w44Var.V(i2);
                        w44Var.E(i2, ul.M(-9.0f));
                        w44Var.j(0, null);
                    }
                }
                return;
            case 4:
                x34 x34Var2 = w44Var.u1;
                if (x34Var2 != null) {
                    x34Var2.p();
                    return;
                }
                return;
            default:
                w44Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", uic.h(w44Var.d1).e());
                w44Var.Z1.presentFragment(new gw1(bundle));
                return;
        }
    }
}

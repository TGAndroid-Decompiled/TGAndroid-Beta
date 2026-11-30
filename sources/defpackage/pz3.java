package defpackage;

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class pz3 implements Runnable {
    public final byte a;
    public final x24 b;

    public pz3(x24 x24Var, byte b) {
        this.a = b;
        this.b = x24Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x24 x24Var = this.b;
        switch (b) {
            case 0:
                x24Var.X(false);
                x24Var.C();
                return;
            case 1:
                h14 h14Var = x24Var.S;
                if (h14Var != null) {
                    h14Var.F(true);
                    return;
                }
                return;
            case 2:
                y14 y14Var = x24Var.u1;
                if (y14Var != null) {
                    y14Var.s(x24Var.S.h);
                    return;
                }
                return;
            case 3:
                ArrayList<l14> emojipacks = x24Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = x24Var.S.s;
                        char[] cArr = sx3.a;
                        int i2 = sparseIntArray.get(i + 8);
                        x24Var.Q.F0();
                        x24Var.U(i2);
                        x24Var.E(i2, gl.M(-9.0f));
                        x24Var.j(0, null);
                    }
                }
                return;
            case 4:
                y14 y14Var2 = x24Var.u1;
                if (y14Var2 != null) {
                    y14Var2.p();
                    return;
                }
                return;
            default:
                x24Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", pdc.h(x24Var.d1).e());
                x24Var.Z1.presentFragment(new cv1(bundle));
                return;
        }
    }
}

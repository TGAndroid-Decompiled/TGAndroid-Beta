package defpackage;

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class p04 implements Runnable {
    public final byte a;
    public final x34 b;

    public p04(x34 x34Var, byte b) {
        this.a = b;
        this.b = x34Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x34 x34Var = this.b;
        switch (b) {
            case 0:
                x34Var.Y(false);
                x34Var.C();
                return;
            case 1:
                h24 h24Var = x34Var.S;
                if (h24Var != null) {
                    h24Var.F(true);
                    return;
                }
                return;
            case 2:
                y24 y24Var = x34Var.u1;
                if (y24Var != null) {
                    y24Var.s(x34Var.S.h);
                    return;
                }
                return;
            case 3:
                ArrayList<l24> emojipacks = x34Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = x34Var.S.s;
                        char[] cArr = ty3.a;
                        int i2 = sparseIntArray.get(i + 8);
                        x34Var.Q.G0();
                        x34Var.V(i2);
                        x34Var.F(i2, gl.M(-9.0f));
                        x34Var.j(0, null);
                    }
                }
                return;
            case 4:
                y24 y24Var2 = x34Var.u1;
                if (y24Var2 != null) {
                    y24Var2.p();
                    return;
                }
                return;
            default:
                x34Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", bgc.h(x34Var.d1).e());
                x34Var.Z1.presentFragment(new ov1(bundle));
                return;
        }
    }
}

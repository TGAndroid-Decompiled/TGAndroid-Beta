package defpackage;

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class g24 implements Runnable {
    public final byte a;
    public final o54 b;

    public g24(o54 o54Var, byte b) {
        this.a = b;
        this.b = o54Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o54 o54Var = this.b;
        switch (b) {
            case 0:
                o54Var.Y(false);
                o54Var.C();
                return;
            case 1:
                y34 y34Var = o54Var.S;
                if (y34Var != null) {
                    y34Var.F(true);
                    return;
                }
                return;
            case 2:
                p44 p44Var = o54Var.u1;
                if (p44Var != null) {
                    p44Var.s(o54Var.S.h);
                    return;
                }
                return;
            case 3:
                ArrayList<c44> emojipacks = o54Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = o54Var.S.s;
                        char[] cArr = k04.a;
                        int i2 = sparseIntArray.get(i + 8);
                        o54Var.Q.H0();
                        o54Var.V(i2);
                        o54Var.F(i2, bm.M(-9.0f));
                        o54Var.j(0, null);
                    }
                }
                return;
            case 4:
                p44 p44Var2 = o54Var.u1;
                if (p44Var2 != null) {
                    p44Var2.p();
                    return;
                }
                return;
            default:
                o54Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", dlc.h(o54Var.d1).e());
                o54Var.Z1.presentFragment(new gw1(bundle));
                return;
        }
    }
}

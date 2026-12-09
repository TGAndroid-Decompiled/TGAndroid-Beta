package defpackage;

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class t14 implements Runnable {
    public final byte a;
    public final a54 b;

    public t14(a54 a54Var, byte b) {
        this.a = b;
        this.b = a54Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a54 a54Var = this.b;
        switch (b) {
            case 0:
                a54Var.Y(false);
                a54Var.C();
                return;
            case 1:
                k34 k34Var = a54Var.S;
                if (k34Var != null) {
                    k34Var.F(true);
                    return;
                }
                return;
            case 2:
                b44 b44Var = a54Var.u1;
                if (b44Var != null) {
                    b44Var.s(a54Var.S.h);
                    return;
                }
                return;
            case 3:
                ArrayList<o34> emojipacks = a54Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = a54Var.S.s;
                        char[] cArr = wz3.a;
                        int i2 = sparseIntArray.get(i + 8);
                        a54Var.Q.G0();
                        a54Var.V(i2);
                        a54Var.F(i2, bm.M(-9.0f));
                        a54Var.j(0, null);
                    }
                }
                return;
            case 4:
                b44 b44Var2 = a54Var.u1;
                if (b44Var2 != null) {
                    b44Var2.p();
                    return;
                }
                return;
            default:
                a54Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", njc.h(a54Var.d1).e());
                a54Var.Z1.presentFragment(new kw1(bundle));
                return;
        }
    }
}

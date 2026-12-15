package defpackage;

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class e24 implements Runnable {
    public final byte a;
    public final m54 b;

    public e24(m54 m54Var, byte b) {
        this.a = b;
        this.b = m54Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m54 m54Var = this.b;
        switch (b) {
            case 0:
                m54Var.Y(false);
                m54Var.C();
                return;
            case 1:
                w34 w34Var = m54Var.S;
                if (w34Var != null) {
                    w34Var.F(true);
                    return;
                }
                return;
            case 2:
                n44 n44Var = m54Var.u1;
                if (n44Var != null) {
                    n44Var.s(m54Var.S.h);
                    return;
                }
                return;
            case 3:
                ArrayList<a44> emojipacks = m54Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = m54Var.S.s;
                        char[] cArr = i04.a;
                        int i2 = sparseIntArray.get(i + 8);
                        m54Var.Q.H0();
                        m54Var.V(i2);
                        m54Var.E(i2, bm.M(-9.0f));
                        m54Var.j(0, null);
                    }
                }
                return;
            case 4:
                n44 n44Var2 = m54Var.u1;
                if (n44Var2 != null) {
                    n44Var2.p();
                    return;
                }
                return;
            default:
                m54Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", wkc.h(m54Var.d1).e());
                m54Var.Z1.presentFragment(new gw1(bundle));
                return;
        }
    }
}

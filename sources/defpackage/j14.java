package defpackage;

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class j14 implements Runnable {
    public final byte a;
    public final r44 b;

    public j14(r44 r44Var, byte b) {
        this.a = b;
        this.b = r44Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r44 r44Var = this.b;
        switch (b) {
            case 0:
                r44Var.Y(false);
                r44Var.B();
                return;
            case 1:
                b34 b34Var = r44Var.S;
                if (b34Var != null) {
                    b34Var.F(true);
                    return;
                }
                return;
            case 2:
                s34 s34Var = r44Var.u1;
                if (s34Var != null) {
                    s34Var.s(r44Var.S.h);
                    return;
                }
                return;
            case 3:
                ArrayList<f34> emojipacks = r44Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = r44Var.S.s;
                        char[] cArr = mz3.a;
                        int i2 = sparseIntArray.get(i + 8);
                        r44Var.Q.G0();
                        r44Var.V(i2);
                        r44Var.E(i2, ol.M(-9.0f));
                        r44Var.j(0, null);
                    }
                }
                return;
            case 4:
                s34 s34Var2 = r44Var.u1;
                if (s34Var2 != null) {
                    s34Var2.p();
                    return;
                }
                return;
            default:
                r44Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ygc.h(r44Var.d1).e());
                r44Var.Z1.presentFragment(new bw1(bundle));
                return;
        }
    }
}

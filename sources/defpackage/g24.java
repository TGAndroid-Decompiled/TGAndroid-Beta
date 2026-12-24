package defpackage;

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class g24 implements Runnable {
    public final byte a;
    public final n54 b;

    public g24(n54 n54Var, byte b) {
        this.a = b;
        this.b = n54Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n54 n54Var = this.b;
        switch (b) {
            case 0:
                n54Var.X(false);
                n54Var.C();
                return;
            case 1:
                y34 y34Var = n54Var.S;
                if (y34Var != null) {
                    y34Var.F(true);
                    return;
                }
                return;
            case 2:
                o44 o44Var = n54Var.u1;
                if (o44Var != null) {
                    o44Var.s(n54Var.S.h);
                    return;
                }
                return;
            case 3:
                ArrayList<b44> emojipacks = n54Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = n54Var.S.s;
                        char[] cArr = l04.a;
                        int i2 = sparseIntArray.get(i + 8);
                        n54Var.Q.I0();
                        n54Var.U(i2);
                        n54Var.E(i2, bm.M(-9.0f));
                        n54Var.j(0, null);
                    }
                }
                return;
            case 4:
                o44 o44Var2 = n54Var.u1;
                if (o44Var2 != null) {
                    o44Var2.p();
                    return;
                }
                return;
            default:
                n54Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", znc.h(n54Var.d1).e());
                n54Var.Z1.presentFragment(new zv1(bundle));
                return;
        }
    }
}

package defpackage;

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class c54 implements Runnable {
    public final byte a;
    public final i84 b;

    public c54(i84 i84Var, byte b) {
        this.a = b;
        this.b = i84Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i84 i84Var = this.b;
        switch (b) {
            case 0:
                i84Var.X(false);
                i84Var.B();
                return;
            case 1:
                t64 t64Var = i84Var.V;
                if (t64Var != null) {
                    t64Var.F(true);
                    return;
                }
                return;
            case 2:
                j74 j74Var = i84Var.x1;
                if (j74Var != null) {
                    j74Var.s(i84Var.V.h);
                    return;
                }
                return;
            case 3:
                ArrayList<w64> emojipacks = i84Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = i84Var.V.s;
                        char[] cArr = f34.a;
                        int i2 = sparseIntArray.get(i + 8);
                        i84Var.T.I0();
                        i84Var.U(i2);
                        i84Var.D(i2, cm.M(-9.0f));
                        i84Var.j(0, null);
                    }
                }
                return;
            case 4:
                j74 j74Var2 = i84Var.x1;
                if (j74Var2 != null) {
                    j74Var2.p();
                    return;
                }
                return;
            default:
                i84Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ztc.h(i84Var.g1).e());
                i84Var.c2.presentFragment(new zw1(bundle));
                return;
        }
    }
}

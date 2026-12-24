package defpackage;

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class j64 implements Runnable {
    public final byte a;
    public final p94 b;

    public j64(p94 p94Var, byte b) {
        this.a = b;
        this.b = p94Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p94 p94Var = this.b;
        switch (b) {
            case 0:
                p94Var.X(false);
                p94Var.C();
                return;
            case 1:
                a84 a84Var = p94Var.V;
                if (a84Var != null) {
                    a84Var.F(true);
                    return;
                }
                return;
            case 2:
                q84 q84Var = p94Var.x1;
                if (q84Var != null) {
                    q84Var.s(p94Var.V.h);
                    return;
                }
                return;
            case 3:
                ArrayList<d84> emojipacks = p94Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = p94Var.V.s;
                        char[] cArr = n44.a;
                        int i2 = sparseIntArray.get(i + 8);
                        p94Var.T.I0();
                        p94Var.U(i2);
                        p94Var.E(i2, cn.M(-9.0f));
                        p94Var.j(0, null);
                    }
                }
                return;
            case 4:
                q84 q84Var2 = p94Var.x1;
                if (q84Var2 != null) {
                    q84Var2.p();
                    return;
                }
                return;
            default:
                p94Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", hwc.h(p94Var.g1).e());
                p94Var.c2.presentFragment(new yx1(bundle));
                return;
        }
    }
}

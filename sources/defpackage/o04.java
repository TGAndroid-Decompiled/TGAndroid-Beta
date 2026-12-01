package defpackage;

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class o04 implements Runnable {
    public final byte a;
    public final w34 b;

    public o04(w34 w34Var, byte b) {
        this.a = b;
        this.b = w34Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w34 w34Var = this.b;
        switch (b) {
            case 0:
                w34Var.Y(false);
                w34Var.C();
                return;
            case 1:
                g24 g24Var = w34Var.S;
                if (g24Var != null) {
                    g24Var.F(true);
                    return;
                }
                return;
            case 2:
                x24 x24Var = w34Var.u1;
                if (x24Var != null) {
                    x24Var.s(w34Var.S.h);
                    return;
                }
                return;
            case 3:
                ArrayList<k24> emojipacks = w34Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = w34Var.S.s;
                        char[] cArr = sy3.a;
                        int i2 = sparseIntArray.get(i + 8);
                        w34Var.Q.G0();
                        w34Var.V(i2);
                        w34Var.F(i2, gl.M(-9.0f));
                        w34Var.j(0, null);
                    }
                }
                return;
            case 4:
                x24 x24Var2 = w34Var.u1;
                if (x24Var2 != null) {
                    x24Var2.p();
                    return;
                }
                return;
            default:
                w34Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", dgc.h(w34Var.d1).e());
                w34Var.Z1.presentFragment(new ov1(bundle));
                return;
        }
    }
}

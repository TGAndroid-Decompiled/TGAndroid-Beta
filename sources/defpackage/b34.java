package defpackage;

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class b34 implements Runnable {
    public final byte a;
    public final u54 b;

    public b34(u54 u54Var, byte b) {
        this.a = b;
        this.b = u54Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u54 u54Var = this.b;
        switch (b) {
            case 0:
                g44 g44Var = u54Var.V;
                if (g44Var != null) {
                    g44Var.F(true);
                    return;
                }
                return;
            case 1:
                w44 w44Var = u54Var.x1;
                if (w44Var != null) {
                    w44Var.r(u54Var.V.h);
                    return;
                }
                return;
            case 2:
                u54Var.Y(false);
                u54Var.B();
                return;
            case 3:
                ArrayList<j44> emojipacks = u54Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = u54Var.V.s;
                        char[] cArr = g14.a;
                        int i2 = sparseIntArray.get(i + 8);
                        u54Var.T.I0();
                        u54Var.U(i2);
                        u54Var.D(i2, nm.M(-9.0f));
                        u54Var.j(0, null);
                    }
                }
                return;
            case 4:
                w44 w44Var2 = u54Var.x1;
                if (w44Var2 != null) {
                    w44Var2.p();
                    return;
                }
                return;
            default:
                u54Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", t9f.h(u54Var.g1).e());
                u54Var.c2.presentFragment(new yv1(bundle));
                return;
        }
    }
}

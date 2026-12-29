package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class m34 implements Runnable {
    public final byte a;
    public final o54 b;

    public m34(o54 o54Var, byte b) {
        this.a = b;
        this.b = o54Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o54 o54Var = this.b;
        switch (b) {
            case 0:
                i34 i34Var = o54Var.x.U.K0;
                if (!i34Var.J) {
                    i34Var.d(true);
                    Utilities.C(new m34(o54Var, (byte) 1), new n54(o54Var, (byte) 0));
                    return;
                }
                return;
            default:
                ArrayList arrayList = o54Var.r;
                ArrayList arrayList2 = o54Var.h;
                p54 p54Var = o54Var.x;
                u54 u54Var = p54Var.U;
                if (p54Var.Q == o54Var.b) {
                    arrayList2.remove(arrayList);
                    p54Var.I = o54Var.c;
                    p54Var.J = o54Var.d;
                    p54Var.K = o54Var.e;
                    p54Var.L = o54Var.f;
                    p54Var.M = arrayList2;
                    p54Var.N = o54Var.n;
                    p54Var.O = new ArrayList(arrayList);
                    u54Var.K0.d(false);
                    gh9 adapter = u54Var.H0.getAdapter();
                    p54 p54Var2 = u54Var.D0;
                    if (adapter != p54Var2) {
                        u54Var.H0.setAdapter(p54Var2);
                    }
                    p54Var.f();
                    return;
                }
                return;
        }
    }
}

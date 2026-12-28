package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class l34 implements Runnable {
    public final byte a;
    public final n54 b;

    public l34(n54 n54Var, byte b) {
        this.a = b;
        this.b = n54Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n54 n54Var = this.b;
        switch (b) {
            case 0:
                h34 h34Var = n54Var.x.U.K0;
                if (!h34Var.J) {
                    h34Var.d(true);
                    Utilities.C(new l34(n54Var, (byte) 1), new m54(n54Var, (byte) 0));
                    return;
                }
                return;
            default:
                ArrayList arrayList = n54Var.r;
                ArrayList arrayList2 = n54Var.h;
                o54 o54Var = n54Var.x;
                t54 t54Var = o54Var.U;
                if (o54Var.Q == n54Var.b) {
                    arrayList2.remove(arrayList);
                    o54Var.I = n54Var.c;
                    o54Var.J = n54Var.d;
                    o54Var.K = n54Var.e;
                    o54Var.L = n54Var.f;
                    o54Var.M = arrayList2;
                    o54Var.N = n54Var.n;
                    o54Var.O = new ArrayList(arrayList);
                    t54Var.K0.d(false);
                    of9 adapter = t54Var.H0.getAdapter();
                    o54 o54Var2 = t54Var.D0;
                    if (adapter != o54Var2) {
                        t54Var.H0.setAdapter(o54Var2);
                    }
                    o54Var.f();
                    return;
                }
                return;
        }
    }
}

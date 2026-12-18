package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class r54 implements Runnable {
    public final byte a;
    public final c84 b;

    public r54(c84 c84Var, byte b) {
        this.a = b;
        this.b = c84Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c84 c84Var = this.b;
        switch (b) {
            case 0:
                if (!c84Var.a()) {
                    c84Var.x.U.K0.d(true);
                    Utilities.B(new r54(c84Var, (byte) 1), new b84(c84Var, (byte) 0));
                    return;
                }
                return;
            default:
                ArrayList arrayList = c84Var.r;
                ArrayList arrayList2 = c84Var.h;
                d84 d84Var = c84Var.x;
                i84 i84Var = d84Var.U;
                if (d84Var.Q == c84Var.b) {
                    arrayList2.remove(arrayList);
                    d84Var.I = c84Var.c;
                    d84Var.J = c84Var.d;
                    d84Var.K = c84Var.e;
                    d84Var.L = c84Var.f;
                    d84Var.M = arrayList2;
                    d84Var.N = c84Var.n;
                    d84Var.O = new ArrayList(arrayList);
                    i84Var.K0.d(false);
                    gn9 adapter = i84Var.H0.getAdapter();
                    d84 d84Var2 = i84Var.D0;
                    if (adapter != d84Var2) {
                        i84Var.H0.setAdapter(d84Var2);
                    }
                    d84Var.f();
                    return;
                }
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class s64 implements Runnable {
    public final byte a;
    public final d94 b;

    public s64(d94 d94Var, byte b) {
        this.a = b;
        this.b = d94Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d94 d94Var = this.b;
        switch (b) {
            case 0:
                w64 w64Var = d94Var.x.U.K0;
                if (!w64Var.J) {
                    w64Var.d(true);
                    Utilities.B(new s64(d94Var, (byte) 1), new c94(d94Var, (byte) 0));
                    return;
                }
                return;
            default:
                ArrayList arrayList = d94Var.r;
                ArrayList arrayList2 = d94Var.h;
                e94 e94Var = d94Var.x;
                j94 j94Var = e94Var.U;
                if (e94Var.Q == d94Var.b) {
                    arrayList2.remove(arrayList);
                    e94Var.I = d94Var.c;
                    e94Var.J = d94Var.d;
                    e94Var.K = d94Var.e;
                    e94Var.L = d94Var.f;
                    e94Var.M = arrayList2;
                    e94Var.N = d94Var.n;
                    e94Var.O = new ArrayList(arrayList);
                    j94Var.K0.d(false);
                    to9 adapter = j94Var.H0.getAdapter();
                    e94 e94Var2 = j94Var.D0;
                    if (adapter != e94Var2) {
                        j94Var.H0.setAdapter(e94Var2);
                    }
                    e94Var.f();
                    return;
                }
                return;
        }
    }
}

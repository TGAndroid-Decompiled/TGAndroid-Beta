package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class s14 implements Runnable {
    public final byte a;
    public final r34 b;

    public s14(r34 r34Var, byte b) {
        this.a = b;
        this.b = r34Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r34 r34Var = this.b;
        switch (b) {
            case 0:
                o14 o14Var = r34Var.x.U.K0;
                if (!o14Var.J) {
                    o14Var.d(true);
                    Utilities.C(new s14(r34Var, (byte) 1), new q34(r34Var, (byte) 0));
                    return;
                }
                return;
            default:
                ArrayList arrayList = r34Var.r;
                ArrayList arrayList2 = r34Var.h;
                s34 s34Var = r34Var.x;
                w34 w34Var = s34Var.U;
                if (s34Var.Q == r34Var.b) {
                    arrayList2.remove(arrayList);
                    s34Var.I = r34Var.c;
                    s34Var.J = r34Var.d;
                    s34Var.K = r34Var.e;
                    s34Var.L = r34Var.f;
                    s34Var.M = arrayList2;
                    s34Var.N = r34Var.n;
                    s34Var.O = new ArrayList(arrayList);
                    w34Var.K0.d(false);
                    vb9 adapter = w34Var.H0.getAdapter();
                    s34 s34Var2 = w34Var.D0;
                    if (adapter != s34Var2) {
                        w34Var.H0.setAdapter(s34Var2);
                    }
                    s34Var.f();
                    return;
                }
                return;
        }
    }
}

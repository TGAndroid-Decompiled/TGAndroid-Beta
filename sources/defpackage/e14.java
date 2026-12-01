package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class e14 implements Runnable {
    public final byte a;
    public final r34 b;

    public e14(r34 r34Var, byte b) {
        this.a = b;
        this.b = r34Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r34 r34Var = this.b;
        switch (b) {
            case 0:
                j14 j14Var = r34Var.x.R.H0;
                if (!j14Var.G) {
                    j14Var.d(true);
                    Utilities.B(new e14(r34Var, (byte) 1), new q34(r34Var, (byte) 0));
                    return;
                }
                return;
            default:
                ArrayList arrayList = r34Var.r;
                ArrayList arrayList2 = r34Var.h;
                s34 s34Var = r34Var.x;
                x34 x34Var = s34Var.R;
                if (s34Var.N == r34Var.b) {
                    arrayList2.remove(arrayList);
                    s34Var.F = r34Var.c;
                    s34Var.G = r34Var.d;
                    s34Var.H = r34Var.e;
                    s34Var.I = r34Var.f;
                    s34Var.J = arrayList2;
                    s34Var.K = r34Var.n;
                    s34Var.L = new ArrayList(arrayList);
                    x34Var.H0.d(false);
                    bc9 adapter = x34Var.E0.getAdapter();
                    s34 s34Var2 = x34Var.A0;
                    if (adapter != s34Var2) {
                        x34Var.E0.setAdapter(s34Var2);
                    }
                    s34Var.f();
                    return;
                }
                return;
        }
    }
}

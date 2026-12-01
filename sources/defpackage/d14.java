package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class d14 implements Runnable {
    public final byte a;
    public final q34 b;

    public d14(q34 q34Var, byte b) {
        this.a = b;
        this.b = q34Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q34 q34Var = this.b;
        switch (b) {
            case 0:
                i14 i14Var = q34Var.x.R.H0;
                if (!i14Var.G) {
                    i14Var.d(true);
                    Utilities.B(new d14(q34Var, (byte) 1), new p34(q34Var, (byte) 0));
                    return;
                }
                return;
            default:
                ArrayList arrayList = q34Var.r;
                ArrayList arrayList2 = q34Var.h;
                r34 r34Var = q34Var.x;
                w34 w34Var = r34Var.R;
                if (r34Var.N == q34Var.b) {
                    arrayList2.remove(arrayList);
                    r34Var.F = q34Var.c;
                    r34Var.G = q34Var.d;
                    r34Var.H = q34Var.e;
                    r34Var.I = q34Var.f;
                    r34Var.J = arrayList2;
                    r34Var.K = q34Var.n;
                    r34Var.L = new ArrayList(arrayList);
                    w34Var.H0.d(false);
                    yb9 adapter = w34Var.E0.getAdapter();
                    r34 r34Var2 = w34Var.A0;
                    if (adapter != r34Var2) {
                        w34Var.E0.setAdapter(r34Var2);
                    }
                    r34Var.f();
                    return;
                }
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class a14 implements Runnable {
    public final byte a;
    public final n34 b;

    public a14(n34 n34Var, byte b) {
        this.a = b;
        this.b = n34Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n34 n34Var = this.b;
        switch (b) {
            case 0:
                f14 f14Var = n34Var.x.R.H0;
                if (!f14Var.G) {
                    f14Var.d(true);
                    Utilities.B(new a14(n34Var, (byte) 1), new m34(n34Var, (byte) 0));
                    return;
                }
                return;
            default:
                ArrayList arrayList = n34Var.r;
                ArrayList arrayList2 = n34Var.h;
                o34 o34Var = n34Var.x;
                t34 t34Var = o34Var.R;
                if (o34Var.N == n34Var.b) {
                    arrayList2.remove(arrayList);
                    o34Var.F = n34Var.c;
                    o34Var.G = n34Var.d;
                    o34Var.H = n34Var.e;
                    o34Var.I = n34Var.f;
                    o34Var.J = arrayList2;
                    o34Var.K = n34Var.n;
                    o34Var.L = new ArrayList(arrayList);
                    t34Var.H0.d(false);
                    aa9 adapter = t34Var.E0.getAdapter();
                    o34 o34Var2 = t34Var.A0;
                    if (adapter != o34Var2) {
                        t34Var.E0.setAdapter(o34Var2);
                    }
                    o34Var.f();
                    return;
                }
                return;
        }
    }
}

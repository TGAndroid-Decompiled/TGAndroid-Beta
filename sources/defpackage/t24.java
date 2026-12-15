package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class t24 implements Runnable {
    public final byte a;
    public final g54 b;

    public t24(g54 g54Var, byte b) {
        this.a = b;
        this.b = g54Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g54 g54Var = this.b;
        switch (b) {
            case 0:
                y24 y24Var = g54Var.x.R.H0;
                if (!y24Var.G) {
                    y24Var.d(true);
                    Utilities.B(new t24(g54Var, (byte) 1), new f54(g54Var, (byte) 0));
                    return;
                }
                return;
            default:
                ArrayList arrayList = g54Var.r;
                ArrayList arrayList2 = g54Var.h;
                h54 h54Var = g54Var.x;
                m54 m54Var = h54Var.R;
                if (h54Var.N == g54Var.b) {
                    arrayList2.remove(arrayList);
                    h54Var.F = g54Var.c;
                    h54Var.G = g54Var.d;
                    h54Var.H = g54Var.e;
                    h54Var.I = g54Var.f;
                    h54Var.J = arrayList2;
                    h54Var.K = g54Var.n;
                    h54Var.L = new ArrayList(arrayList);
                    m54Var.H0.d(false);
                    fg9 adapter = m54Var.E0.getAdapter();
                    h54 h54Var2 = m54Var.A0;
                    if (adapter != h54Var2) {
                        m54Var.E0.setAdapter(h54Var2);
                    }
                    h54Var.f();
                    return;
                }
                return;
        }
    }
}

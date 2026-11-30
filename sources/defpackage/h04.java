package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class h04 implements Runnable {
    public final byte a;
    public final u24 b;

    public h04(u24 u24Var, byte b) {
        this.a = b;
        this.b = u24Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u24 u24Var = this.b;
        switch (b) {
            case 0:
                m04 m04Var = u24Var.x.R.H0;
                if (!m04Var.G) {
                    m04Var.d(true);
                    Utilities.B(new h04(u24Var, (byte) 1), new t24(u24Var, (byte) 0));
                    return;
                }
                return;
            default:
                ArrayList arrayList = u24Var.r;
                ArrayList arrayList2 = u24Var.h;
                v24 v24Var = u24Var.x;
                a34 a34Var = v24Var.R;
                if (v24Var.N == u24Var.b) {
                    arrayList2.remove(arrayList);
                    v24Var.F = u24Var.c;
                    v24Var.G = u24Var.d;
                    v24Var.H = u24Var.e;
                    v24Var.I = u24Var.f;
                    v24Var.J = arrayList2;
                    v24Var.K = u24Var.n;
                    v24Var.L = new ArrayList(arrayList);
                    a34Var.H0.d(false);
                    xa9 adapter = a34Var.E0.getAdapter();
                    v24 v24Var2 = a34Var.A0;
                    if (adapter != v24Var2) {
                        a34Var.E0.setAdapter(v24Var2);
                    }
                    v24Var.f();
                    return;
                }
                return;
        }
    }
}

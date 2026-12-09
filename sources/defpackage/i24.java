package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class i24 implements Runnable {
    public final byte a;
    public final u44 b;

    public i24(u44 u44Var, byte b) {
        this.a = b;
        this.b = u44Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u44 u44Var = this.b;
        switch (b) {
            case 0:
                m24 m24Var = u44Var.x.R.H0;
                if (!m24Var.G) {
                    m24Var.d(true);
                    Utilities.B(new i24(u44Var, (byte) 1), new t44(u44Var, (byte) 0));
                    return;
                }
                return;
            default:
                ArrayList arrayList = u44Var.r;
                ArrayList arrayList2 = u44Var.h;
                v44 v44Var = u44Var.x;
                a54 a54Var = v44Var.R;
                if (v44Var.N == u44Var.b) {
                    arrayList2.remove(arrayList);
                    v44Var.F = u44Var.c;
                    v44Var.G = u44Var.d;
                    v44Var.H = u44Var.e;
                    v44Var.I = u44Var.f;
                    v44Var.J = arrayList2;
                    v44Var.K = u44Var.n;
                    v44Var.L = new ArrayList(arrayList);
                    a54Var.H0.d(false);
                    mf9 adapter = a54Var.E0.getAdapter();
                    v44 v44Var2 = a54Var.A0;
                    if (adapter != v44Var2) {
                        a54Var.E0.setAdapter(v44Var2);
                    }
                    v44Var.f();
                    return;
                }
                return;
        }
    }
}

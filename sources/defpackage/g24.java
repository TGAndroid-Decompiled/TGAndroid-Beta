package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class g24 implements Runnable {
    public final byte a;
    public final s44 b;

    public g24(s44 s44Var, byte b) {
        this.a = b;
        this.b = s44Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s44 s44Var = this.b;
        switch (b) {
            case 0:
                k24 k24Var = s44Var.x.R.H0;
                if (!k24Var.G) {
                    k24Var.d(true);
                    Utilities.B(new g24(s44Var, (byte) 1), new r44(s44Var, (byte) 0));
                    return;
                }
                return;
            default:
                ArrayList arrayList = s44Var.r;
                ArrayList arrayList2 = s44Var.h;
                t44 t44Var = s44Var.x;
                y44 y44Var = t44Var.R;
                if (t44Var.N == s44Var.b) {
                    arrayList2.remove(arrayList);
                    t44Var.F = s44Var.c;
                    t44Var.G = s44Var.d;
                    t44Var.H = s44Var.e;
                    t44Var.I = s44Var.f;
                    t44Var.J = arrayList2;
                    t44Var.K = s44Var.n;
                    t44Var.L = new ArrayList(arrayList);
                    y44Var.H0.d(false);
                    df9 adapter = y44Var.E0.getAdapter();
                    t44 t44Var2 = y44Var.A0;
                    if (adapter != t44Var2) {
                        y44Var.E0.setAdapter(t44Var2);
                    }
                    t44Var.f();
                    return;
                }
                return;
        }
    }
}

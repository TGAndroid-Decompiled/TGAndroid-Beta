package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class e04 implements Runnable {
    public final byte a;
    public final r24 b;

    public e04(r24 r24Var, byte b) {
        this.a = b;
        this.b = r24Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r24 r24Var = this.b;
        switch (b) {
            case 0:
                j04 j04Var = r24Var.x.R.H0;
                if (!j04Var.G) {
                    j04Var.d(true);
                    Utilities.B(new e04(r24Var, (byte) 1), new q24(r24Var, (byte) 0));
                    return;
                }
                return;
            default:
                ArrayList arrayList = r24Var.r;
                ArrayList arrayList2 = r24Var.h;
                s24 s24Var = r24Var.x;
                x24 x24Var = s24Var.R;
                if (s24Var.N == r24Var.b) {
                    arrayList2.remove(arrayList);
                    s24Var.F = r24Var.c;
                    s24Var.G = r24Var.d;
                    s24Var.H = r24Var.e;
                    s24Var.I = r24Var.f;
                    s24Var.J = arrayList2;
                    s24Var.K = r24Var.n;
                    s24Var.L = new ArrayList(arrayList);
                    x24Var.H0.d(false);
                    r99 adapter = x24Var.E0.getAdapter();
                    s24 s24Var2 = x24Var.A0;
                    if (adapter != s24Var2) {
                        x24Var.E0.setAdapter(s24Var2);
                    }
                    s24Var.f();
                    return;
                }
                return;
        }
    }
}

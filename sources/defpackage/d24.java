package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class d24 implements Runnable {
    public final byte a;
    public final q44 b;

    public d24(q44 q44Var, byte b) {
        this.a = b;
        this.b = q44Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q44 q44Var = this.b;
        switch (b) {
            case 0:
                i24 i24Var = q44Var.x.R.H0;
                if (!i24Var.G) {
                    i24Var.d(true);
                    Utilities.B(new d24(q44Var, (byte) 1), new p44(q44Var, (byte) 0));
                    return;
                }
                return;
            default:
                ArrayList arrayList = q44Var.r;
                ArrayList arrayList2 = q44Var.h;
                r44 r44Var = q44Var.x;
                w44 w44Var = r44Var.R;
                if (r44Var.N == q44Var.b) {
                    arrayList2.remove(arrayList);
                    r44Var.F = q44Var.c;
                    r44Var.G = q44Var.d;
                    r44Var.H = q44Var.e;
                    r44Var.I = q44Var.f;
                    r44Var.J = arrayList2;
                    r44Var.K = q44Var.n;
                    r44Var.L = new ArrayList(arrayList);
                    w44Var.H0.d(false);
                    ie9 adapter = w44Var.E0.getAdapter();
                    r44 r44Var2 = w44Var.A0;
                    if (adapter != r44Var2) {
                        w44Var.E0.setAdapter(r44Var2);
                    }
                    r44Var.f();
                    return;
                }
                return;
        }
    }
}

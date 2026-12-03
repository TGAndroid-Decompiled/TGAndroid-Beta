package defpackage;

import org.telegram.tgnet.TLRPC;
public final class u57 extends lp {
    public final a67 c;

    public u57(a67 a67Var) {
        this.c = a67Var;
    }

    @Override
    public final int i(int i) {
        a67 a67Var = this.c;
        q57 q57Var = a67Var.f;
        if (i != 0) {
            int i2 = i - 1;
            Object J = q57Var.J(i2);
            if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                return 100;
            }
            if (J instanceof TLRPC.Document) {
                return 20;
            }
            if (q57Var.I() != null || q57Var.V != null) {
                i = i2;
            }
            t57 t57Var = a67Var.d;
            t57Var.z1();
            return t57Var.R.get(i);
        }
        return 100;
    }
}

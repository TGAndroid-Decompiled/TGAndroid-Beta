package defpackage;

import org.telegram.tgnet.TLRPC;
public final class a57 extends xo {
    public final g57 c;

    public a57(g57 g57Var) {
        this.c = g57Var;
    }

    @Override
    public final int i(int i) {
        g57 g57Var = this.c;
        w47 w47Var = g57Var.f;
        if (i != 0) {
            int i2 = i - 1;
            Object J = w47Var.J(i2);
            if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                return 100;
            }
            if (J instanceof TLRPC.Document) {
                return 20;
            }
            if (w47Var.I() != null || w47Var.V != null) {
                i = i2;
            }
            z47 z47Var = g57Var.d;
            z47Var.z1();
            return z47Var.R.get(i);
        }
        return 100;
    }
}

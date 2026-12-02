package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t57 extends kp {
    public final z57 c;

    public t57(z57 z57Var) {
        this.c = z57Var;
    }

    @Override
    public final int i(int i) {
        z57 z57Var = this.c;
        p57 p57Var = z57Var.f;
        if (i != 0) {
            int i2 = i - 1;
            Object J = p57Var.J(i2);
            if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                return 100;
            }
            if (J instanceof TLRPC.Document) {
                return 20;
            }
            if (p57Var.I() != null || p57Var.V != null) {
                i = i2;
            }
            s57 s57Var = z57Var.d;
            s57Var.z1();
            return s57Var.R.get(i);
        }
        return 100;
    }
}

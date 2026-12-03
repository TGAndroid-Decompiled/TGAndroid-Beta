package defpackage;

import org.telegram.tgnet.TLRPC;
public final class s57 extends kp {
    public final y57 c;

    public s57(y57 y57Var) {
        this.c = y57Var;
    }

    @Override
    public final int i(int i) {
        y57 y57Var = this.c;
        o57 o57Var = y57Var.f;
        if (i != 0) {
            int i2 = i - 1;
            Object J = o57Var.J(i2);
            if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                return 100;
            }
            if (J instanceof TLRPC.Document) {
                return 20;
            }
            if (o57Var.I() != null || o57Var.V != null) {
                i = i2;
            }
            r57 r57Var = y57Var.d;
            r57Var.z1();
            return r57Var.R.get(i);
        }
        return 100;
    }
}

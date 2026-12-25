package defpackage;

import org.telegram.tgnet.TLRPC;
public final class re7 extends zq {
    public final xe7 c;

    public re7(xe7 xe7Var) {
        this.c = xe7Var;
    }

    @Override
    public final int i(int i) {
        xe7 xe7Var = this.c;
        ne7 ne7Var = xe7Var.f;
        if (i != 0) {
            int i2 = i - 1;
            Object J = ne7Var.J(i2);
            if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                return 100;
            }
            if (J instanceof TLRPC.Document) {
                return 20;
            }
            if (ne7Var.I() != null || ne7Var.Y != null) {
                i = i2;
            }
            qe7 qe7Var = xe7Var.d;
            qe7Var.z1();
            return qe7Var.R.get(i);
        }
        return 100;
    }
}

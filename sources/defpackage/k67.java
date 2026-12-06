package defpackage;

import org.telegram.tgnet.TLRPC;
public final class k67 extends qp {
    public final q67 c;

    public k67(q67 q67Var) {
        this.c = q67Var;
    }

    @Override
    public final int i(int i) {
        q67 q67Var = this.c;
        g67 g67Var = q67Var.f;
        if (i != 0) {
            int i2 = i - 1;
            Object J = g67Var.J(i2);
            if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                return 100;
            }
            if (J instanceof TLRPC.Document) {
                return 20;
            }
            if (g67Var.I() != null || g67Var.V != null) {
                i = i2;
            }
            j67 j67Var = q67Var.d;
            j67Var.z1();
            return j67Var.R.get(i);
        }
        return 100;
    }
}

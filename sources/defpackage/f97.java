package defpackage;

import org.telegram.tgnet.TLRPC;
public final class f97 extends yp {
    public final l97 c;

    public f97(l97 l97Var) {
        this.c = l97Var;
    }

    @Override
    public final int i(int i) {
        l97 l97Var = this.c;
        b97 b97Var = l97Var.f;
        if (i != 0) {
            int i2 = i - 1;
            Object J = b97Var.J(i2);
            if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                return 100;
            }
            if (J instanceof TLRPC.Document) {
                return 20;
            }
            if (b97Var.I() != null || b97Var.V != null) {
                i = i2;
            }
            e97 e97Var = l97Var.d;
            e97Var.z1();
            return e97Var.R.get(i);
        }
        return 100;
    }
}

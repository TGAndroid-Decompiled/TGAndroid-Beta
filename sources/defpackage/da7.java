package defpackage;

import org.telegram.tgnet.TLRPC;
public final class da7 extends ca7 {
    public final byte u3;
    public final ga7 v3;

    public da7(ga7 ga7Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.v3 = ga7Var;
        this.u3 = i2;
    }

    @Override
    public final void n0(TLRPC.User user) {
        super.n0(user);
        if (this.u3 == 2) {
            this.v3.b(this);
        }
    }

    @Override
    public final boolean p5() {
        if (this.v3.k) {
            return false;
        }
        return super.p5();
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bb7 extends ab7 {
    public final byte v3;
    public final eb7 w3;

    public bb7(eb7 eb7Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.w3 = eb7Var;
        this.v3 = i2;
    }

    @Override
    public final void n0(TLRPC.User user) {
        super.n0(user);
        if (this.v3 == 2) {
            this.w3.b(this);
        }
    }

    @Override
    public final boolean r5() {
        if (this.w3.k) {
            return false;
        }
        return super.r5();
    }
}

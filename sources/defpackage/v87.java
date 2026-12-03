package defpackage;

import org.telegram.tgnet.TLRPC;
public final class v87 extends u87 {
    public final byte u3;
    public final y87 v3;

    public v87(y87 y87Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.v3 = y87Var;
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
    public final boolean o5() {
        if (this.v3.k) {
            return false;
        }
        return super.o5();
    }
}

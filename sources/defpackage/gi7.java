package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gi7 extends fi7 {
    public final byte C3;
    public final ji7 D3;

    public gi7(ji7 ji7Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.D3 = ji7Var;
        this.C3 = i2;
    }

    @Override
    public final boolean B5() {
        if (this.D3.k) {
            return false;
        }
        return super.B5();
    }

    @Override
    public final void o0(TLRPC.User user) {
        super.o0(user);
        if (this.C3 == 2) {
            this.D3.b(this);
        }
    }
}

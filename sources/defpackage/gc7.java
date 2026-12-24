package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gc7 extends fc7 {
    public final byte B3;
    public final jc7 C3;

    public gc7(jc7 jc7Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.C3 = jc7Var;
        this.B3 = i2;
    }

    @Override
    public final void o0(TLRPC.User user) {
        super.o0(user);
        if (this.B3 == 2) {
            this.C3.b(this);
        }
    }

    @Override
    public final boolean z5() {
        if (this.C3.k) {
            return false;
        }
        return super.z5();
    }
}

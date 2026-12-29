package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ec7 extends dc7 {
    public final byte D3;
    public final hc7 E3;

    public ec7(hc7 hc7Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.E3 = hc7Var;
        this.D3 = i2;
    }

    @Override
    public final boolean D5() {
        if (this.E3.k) {
            return false;
        }
        return super.D5();
    }

    @Override
    public final void o0(k2d k2dVar) {
        super.o0(k2dVar);
        if (this.D3 == 2) {
            this.E3.b(this);
        }
    }
}

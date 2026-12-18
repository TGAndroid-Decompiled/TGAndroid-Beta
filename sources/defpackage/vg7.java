package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vg7 extends ug7 {
    public final byte y3;
    public final yg7 z3;

    public vg7(yg7 yg7Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.z3 = yg7Var;
        this.y3 = i2;
    }

    @Override
    public final void n0(TLRPC.User user) {
        super.n0(user);
        if (this.y3 == 2) {
            this.z3.b(this);
        }
    }

    @Override
    public final boolean u5() {
        if (this.z3.k) {
            return false;
        }
        return super.u5();
    }
}

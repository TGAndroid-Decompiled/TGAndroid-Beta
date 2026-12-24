package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gf7 extends zq {
    public final mf7 c;

    public gf7(mf7 mf7Var) {
        this.c = mf7Var;
    }

    @Override
    public final int i(int i) {
        mf7 mf7Var = this.c;
        cf7 cf7Var = mf7Var.f;
        if (i != 0) {
            int i2 = i - 1;
            Object J = cf7Var.J(i2);
            if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                return 100;
            }
            if (J instanceof TLRPC.Document) {
                return 20;
            }
            if (cf7Var.I() != null || cf7Var.Y != null) {
                i = i2;
            }
            ff7 ff7Var = mf7Var.d;
            ff7Var.z1();
            return ff7Var.R.get(i);
        }
        return 100;
    }
}

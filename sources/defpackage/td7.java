package defpackage;

import org.telegram.tgnet.TLRPC;
public final class td7 extends zp {
    public final zd7 c;

    public td7(zd7 zd7Var) {
        this.c = zd7Var;
    }

    @Override
    public final int i(int i) {
        zd7 zd7Var = this.c;
        pd7 pd7Var = zd7Var.f;
        if (i != 0) {
            int i2 = i - 1;
            Object J = pd7Var.J(i2);
            if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                return 100;
            }
            if (J instanceof TLRPC.Document) {
                return 20;
            }
            if (pd7Var.I() != null || pd7Var.Y != null) {
                i = i2;
            }
            sd7 sd7Var = zd7Var.d;
            sd7Var.z1();
            return sd7Var.R.get(i);
        }
        return 100;
    }
}

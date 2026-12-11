package defpackage;

import org.telegram.tgnet.TLRPC;
public final class c77 extends xp {
    public final i77 c;

    public c77(i77 i77Var) {
        this.c = i77Var;
    }

    @Override
    public final int i(int i) {
        i77 i77Var = this.c;
        y67 y67Var = i77Var.f;
        if (i != 0) {
            int i2 = i - 1;
            Object J = y67Var.J(i2);
            if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                return 100;
            }
            if (J instanceof TLRPC.Document) {
                return 20;
            }
            if (y67Var.I() != null || y67Var.V != null) {
                i = i2;
            }
            b77 b77Var = i77Var.d;
            b77Var.z1();
            return b77Var.R.get(i);
        }
        return 100;
    }
}

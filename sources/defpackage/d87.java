package defpackage;

import org.telegram.tgnet.TLRPC;
public final class d87 extends yp {
    public final j87 c;

    public d87(j87 j87Var) {
        this.c = j87Var;
    }

    @Override
    public final int i(int i) {
        j87 j87Var = this.c;
        z77 z77Var = j87Var.f;
        if (i != 0) {
            int i2 = i - 1;
            Object J = z77Var.J(i2);
            if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                return 100;
            }
            if (J instanceof TLRPC.Document) {
                return 20;
            }
            if (z77Var.I() != null || z77Var.V != null) {
                i = i2;
            }
            c87 c87Var = j87Var.d;
            c87Var.z1();
            return c87Var.R.get(i);
        }
        return 100;
    }
}

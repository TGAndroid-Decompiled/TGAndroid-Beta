package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t37 extends yp {
    public final z37 c;

    public t37(z37 z37Var) {
        this.c = z37Var;
    }

    @Override
    public final int i(int i) {
        z37 z37Var = this.c;
        p37 p37Var = z37Var.f;
        if (i != 0) {
            int i2 = i - 1;
            Object J = p37Var.J(i2);
            if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                return 100;
            }
            if (J instanceof TLRPC.Document) {
                return 20;
            }
            if (p37Var.I() != null || p37Var.V != null) {
                i = i2;
            }
            s37 s37Var = z37Var.d;
            s37Var.z1();
            return s37Var.R.get(i);
        }
        return 100;
    }
}

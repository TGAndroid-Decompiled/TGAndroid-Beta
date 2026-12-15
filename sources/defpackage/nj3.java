package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class nj3 implements qmc {
    public final byte a;
    public final nm3 b;

    public nj3(nm3 nm3Var, byte b) {
        this.a = b;
        this.b = nm3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        nm3 nm3Var = this.b;
        switch (b) {
            case 0:
                nm3Var.Q1 = (Long) obj;
                nm3Var.r5();
                return;
            default:
                nm3Var.r4((TL_account.TL_birthday) obj);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class nj3 implements cqc {
    public final byte a;
    public final om3 b;

    public nj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3Var.Q1 = (Long) obj;
                om3Var.r5();
                return;
            default:
                om3Var.r4((TL_account.TL_birthday) obj);
                return;
        }
    }
}

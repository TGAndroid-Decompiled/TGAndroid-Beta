package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class bi3 implements rfc {
    public final byte a;
    public final bl3 b;

    public bi3(bl3 bl3Var, byte b) {
        this.a = b;
        this.b = bl3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                bl3Var.Q1 = (Long) obj;
                bl3Var.q5();
                return;
            default:
                bl3Var.q4((TL_account.TL_birthday) obj);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class ri3 implements qic {
    public final byte a;
    public final sl3 b;

    public ri3(sl3 sl3Var, byte b) {
        this.a = b;
        this.b = sl3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                sl3Var.Q1 = (Long) obj;
                sl3Var.q5();
                return;
            default:
                sl3Var.q4((TL_account.TL_birthday) obj);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class qi3 implements pic {
    public final byte a;
    public final rl3 b;

    public qi3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                rl3Var.Q1 = (Long) obj;
                rl3Var.q5();
                return;
            default:
                rl3Var.q4((TL_account.TL_birthday) obj);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class eh3 implements ngc {
    public final byte a;
    public final gk3 b;

    public eh3(gk3 gk3Var, byte b) {
        this.a = b;
        this.b = gk3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                gk3Var.Q1 = (Long) obj;
                gk3Var.p5();
                return;
            default:
                gk3Var.p4((TL_account.TL_birthday) obj);
                return;
        }
    }
}

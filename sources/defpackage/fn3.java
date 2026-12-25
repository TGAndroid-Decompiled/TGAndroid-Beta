package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class fn3 implements cxc {
    public final byte a;
    public final eq3 b;

    public fn3(eq3 eq3Var, byte b) {
        this.a = b;
        this.b = eq3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                eq3Var.T1 = (Long) obj;
                eq3Var.y5();
                return;
            default:
                eq3Var.y4((TL_account.TL_birthday) obj);
                return;
        }
    }
}

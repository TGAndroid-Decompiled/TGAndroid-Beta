package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class bj3 implements xkc {
    public final byte a;
    public final am3 b;

    public bj3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                am3Var.Q1 = (Long) obj;
                am3Var.r5();
                return;
            default:
                am3Var.r4((TL_account.TL_birthday) obj);
                return;
        }
    }
}

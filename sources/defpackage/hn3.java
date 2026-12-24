package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class hn3 implements kyc {
    public final byte a;
    public final gq3 b;

    public hn3(gq3 gq3Var, byte b) {
        this.a = b;
        this.b = gq3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        gq3 gq3Var = this.b;
        switch (b) {
            case 0:
                gq3Var.T1 = (Long) obj;
                gq3Var.y5();
                return;
            default:
                gq3Var.y4((TL_account.TL_birthday) obj);
                return;
        }
    }
}

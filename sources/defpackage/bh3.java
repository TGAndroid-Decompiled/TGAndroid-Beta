package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class bh3 implements gfc {
    public final byte a;
    public final dk3 b;

    public bh3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                dk3Var.Q1 = (Long) obj;
                dk3Var.p5();
                return;
            default:
                dk3Var.p4((TL_account.TL_birthday) obj);
                return;
        }
    }
}

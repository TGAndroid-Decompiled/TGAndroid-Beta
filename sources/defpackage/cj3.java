package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class cj3 implements glc {
    public final byte a;
    public final bm3 b;

    public cj3(bm3 bm3Var, byte b) {
        this.a = b;
        this.b = bm3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        bm3 bm3Var = this.b;
        switch (b) {
            case 0:
                bm3Var.Q1 = (Long) obj;
                bm3Var.q5();
                return;
            default:
                bm3Var.q4((TL_account.TL_birthday) obj);
                return;
        }
    }
}

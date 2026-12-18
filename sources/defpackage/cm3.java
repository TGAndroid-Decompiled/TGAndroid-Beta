package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class cm3 implements yvc {
    public final byte a;
    public final bp3 b;

    public cm3(bp3 bp3Var, byte b) {
        this.a = b;
        this.b = bp3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        bp3 bp3Var = this.b;
        switch (b) {
            case 0:
                bp3Var.T1 = (Long) obj;
                bp3Var.z5();
                return;
            default:
                bp3Var.y4((TL_account.TL_birthday) obj);
                return;
        }
    }
}

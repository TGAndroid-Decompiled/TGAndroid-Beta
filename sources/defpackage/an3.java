package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class an3 implements qhe {
    public final byte a;
    public final zp3 b;

    public an3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                zp3Var.T1 = (Long) obj;
                zp3Var.y5();
                return;
            default:
                zp3Var.y4((TL_account.TL_birthday) obj);
                return;
        }
    }
}

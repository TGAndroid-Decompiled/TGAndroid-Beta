package defpackage;

import org.telegram.tgnet.TLRPC;
public final class li5 implements jhe {
    public final byte a;
    public final pl5 b;

    public li5(pl5 pl5Var, byte b) {
        this.a = b;
        this.b = pl5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        pl5 pl5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        switch (b) {
            case 0:
                if (updates != null) {
                    kq7.w1(pl5Var.m1.a).f4(updates, false);
                } else {
                    pl5Var.getClass();
                }
                an.h3(new ei5(pl5Var, (byte) 8));
                return;
            default:
                if (updates != null) {
                    kq7.w1(pl5Var.m1.a).f4(updates, false);
                    return;
                }
                return;
        }
    }
}

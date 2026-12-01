package defpackage;

import org.telegram.tgnet.TLRPC;
public final class jf2 implements ovb {
    public final byte a;
    public final kf2 b;

    public jf2(kf2 kf2Var, byte b) {
        this.a = b;
        this.b = kf2Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        kf2 kf2Var = this.b;
        switch (b) {
            case 0:
                rf2 rf2Var = kf2Var.a;
                rf2Var.N1.d();
                rf2Var.dismiss();
                return;
            default:
                rf2 rf2Var2 = kf2Var.a;
                rf2Var2.N1.d();
                rf2Var2.dismiss();
                return;
        }
    }
}

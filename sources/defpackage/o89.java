package defpackage;

import org.telegram.tgnet.TLObject;
public final class o89 implements Runnable {
    public final byte a;
    public final y89 b;
    public final TLObject c;

    public o89(y89 y89Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = y89Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        y89 y89Var = this.b;
        switch (b) {
            case 0:
                es7.f(y89Var.b).d(new o89(y89Var, tLObject, (byte) 1));
                return;
            default:
                y89Var.b(tLObject);
                return;
        }
    }
}

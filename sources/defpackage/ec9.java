package defpackage;

import org.telegram.tgnet.TLObject;
public final class ec9 implements Runnable {
    public final byte a;
    public final nc9 b;
    public final TLObject c;

    public ec9(nc9 nc9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = nc9Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        nc9 nc9Var = this.b;
        switch (b) {
            case 0:
                ov7.f(nc9Var.b).d(new ec9(nc9Var, tLObject, (byte) 1));
                return;
            default:
                nc9Var.b(tLObject);
                return;
        }
    }
}

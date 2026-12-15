package defpackage;

import org.telegram.tgnet.TLObject;
public final class ic9 implements Runnable {
    public final byte a;
    public final rc9 b;
    public final TLObject c;

    public ic9(rc9 rc9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = rc9Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        rc9 rc9Var = this.b;
        switch (b) {
            case 0:
                sv7.f(rc9Var.b).d(new ic9(rc9Var, tLObject, (byte) 1));
                return;
            default:
                rc9Var.b(tLObject);
                return;
        }
    }
}

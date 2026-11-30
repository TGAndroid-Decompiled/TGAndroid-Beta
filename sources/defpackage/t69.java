package defpackage;

import org.telegram.tgnet.TLObject;
public final class t69 implements Runnable {
    public final byte a;
    public final c79 b;
    public final TLObject c;

    public t69(c79 c79Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = c79Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        c79 c79Var = this.b;
        switch (b) {
            case 0:
                lq7.f(c79Var.b).d(new t69(c79Var, tLObject, (byte) 1));
                return;
            default:
                c79Var.b(tLObject);
                return;
        }
    }
}

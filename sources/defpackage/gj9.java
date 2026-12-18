package defpackage;

import org.telegram.tgnet.TLObject;
public final class gj9 implements Runnable {
    public final byte a;
    public final pj9 b;
    public final TLObject c;

    public gj9(pj9 pj9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = pj9Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        pj9 pj9Var = this.b;
        switch (b) {
            case 0:
                v18.f(pj9Var.b).d(new gj9(pj9Var, tLObject, (byte) 1));
                return;
            default:
                pj9Var.b(tLObject);
                return;
        }
    }
}

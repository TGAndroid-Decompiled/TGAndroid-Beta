package defpackage;

import org.telegram.tgnet.TLObject;
public final class n59 implements Runnable {
    public final byte a;
    public final w59 b;
    public final TLObject c;

    public n59(w59 w59Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = w59Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        w59 w59Var = this.b;
        switch (b) {
            case 0:
                ep7.f(w59Var.b).d(new n59(w59Var, tLObject, (byte) 1));
                return;
            default:
                w59Var.b(tLObject);
                return;
        }
    }
}

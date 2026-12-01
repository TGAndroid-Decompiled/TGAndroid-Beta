package defpackage;

import org.telegram.tgnet.TLObject;
public final class s79 implements Runnable {
    public final byte a;
    public final c89 b;
    public final TLObject c;

    public s79(c89 c89Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = c89Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        c89 c89Var = this.b;
        switch (b) {
            case 0:
                kr7.f(c89Var.b).d(new s79(c89Var, tLObject, (byte) 1));
                return;
            default:
                c89Var.b(tLObject);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLObject;
public final class n89 implements Runnable {
    public final byte a;
    public final x89 b;
    public final TLObject c;

    public n89(x89 x89Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = x89Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        x89 x89Var = this.b;
        switch (b) {
            case 0:
                ds7.f(x89Var.b).d(new n89(x89Var, tLObject, (byte) 1));
                return;
            default:
                x89Var.b(tLObject);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLObject;
public final class ak9 implements Runnable {
    public final byte a;
    public final jk9 b;
    public final TLObject c;

    public ak9(jk9 jk9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = jk9Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        jk9 jk9Var = this.b;
        switch (b) {
            case 0:
                v28.f(jk9Var.b).d(new ak9(jk9Var, tLObject, (byte) 1));
                return;
            default:
                jk9Var.b(tLObject);
                return;
        }
    }
}

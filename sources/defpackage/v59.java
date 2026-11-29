package defpackage;

import org.telegram.tgnet.TLObject;
public final class v59 implements Runnable {
    public final byte a;
    public final e69 b;
    public final TLObject c;

    public v59(e69 e69Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = e69Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        e69 e69Var = this.b;
        switch (b) {
            case 0:
                op7.f(e69Var.b).d(new v59(e69Var, tLObject, (byte) 1));
                return;
            default:
                e69Var.b(tLObject);
                return;
        }
    }
}

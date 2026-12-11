package defpackage;

import org.telegram.tgnet.TLObject;
public final class db9 implements Runnable {
    public final byte a;
    public final mb9 b;
    public final TLObject c;

    public db9(mb9 mb9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = mb9Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        mb9 mb9Var = this.b;
        switch (b) {
            case 0:
                ru7.f(mb9Var.b).d(new db9(mb9Var, tLObject, (byte) 1));
                return;
            default:
                mb9Var.b(tLObject);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLObject;
public final class mb9 implements Runnable {
    public final byte a;
    public final vb9 b;
    public final TLObject c;

    public mb9(vb9 vb9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = vb9Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        vb9 vb9Var = this.b;
        switch (b) {
            case 0:
                dv7.f(vb9Var.b).d(new mb9(vb9Var, tLObject, (byte) 1));
                return;
            default:
                vb9Var.b(tLObject);
                return;
        }
    }
}

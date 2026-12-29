package defpackage;

import org.telegram.tgnet.TLObject;
public final class md9 implements Runnable {
    public final byte a;
    public final vd9 b;
    public final TLObject c;

    public md9(vd9 vd9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = vd9Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        vd9 vd9Var = this.b;
        switch (b) {
            case 0:
                ex7.f(vd9Var.b).d(new md9(vd9Var, tLObject, (byte) 1));
                return;
            default:
                vd9Var.b(tLObject);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLObject;
public final class ge9 implements Runnable {
    public final byte a;
    public final pe9 b;
    public final TLObject c;

    public ge9(pe9 pe9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = pe9Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        pe9 pe9Var = this.b;
        switch (b) {
            case 0:
                xw7.f(pe9Var.b).d(new ge9(pe9Var, tLObject, (byte) 1));
                return;
            default:
                pe9Var.b(tLObject);
                return;
        }
    }
}

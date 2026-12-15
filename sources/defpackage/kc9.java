package defpackage;

import org.telegram.tgnet.TLObject;
public final class kc9 implements Runnable {
    public final byte a;
    public final tc9 b;
    public final TLObject c;

    public kc9(tc9 tc9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = tc9Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        tc9 tc9Var = this.b;
        switch (b) {
            case 0:
                uv7.f(tc9Var.b).d(new kc9(tc9Var, tLObject, (byte) 1));
                return;
            default:
                tc9Var.b(tLObject);
                return;
        }
    }
}

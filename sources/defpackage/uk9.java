package defpackage;

import org.telegram.tgnet.TLObject;
public final class uk9 implements Runnable {
    public final byte a;
    public final dl9 b;
    public final TLObject c;

    public uk9(dl9 dl9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = dl9Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        dl9 dl9Var = this.b;
        switch (b) {
            case 0:
                e38.f(dl9Var.b).d(new uk9(dl9Var, tLObject, (byte) 1));
                return;
            default:
                dl9Var.b(tLObject);
                return;
        }
    }
}

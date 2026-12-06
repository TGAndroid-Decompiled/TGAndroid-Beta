package defpackage;

import org.telegram.tgnet.TLObject;
public final class ga9 implements Runnable {
    public final byte a;
    public final pa9 b;
    public final TLObject c;

    public ga9(pa9 pa9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = pa9Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        pa9 pa9Var = this.b;
        switch (b) {
            case 0:
                yt7.f(pa9Var.b).d(new ga9(pa9Var, tLObject, (byte) 1));
                return;
            default:
                pa9Var.b(tLObject);
                return;
        }
    }
}

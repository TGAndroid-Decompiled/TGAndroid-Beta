package defpackage;

import org.telegram.tgnet.TLObject;
public final class ub9 implements Runnable {
    public final byte a;
    public final dc9 b;
    public final TLObject c;

    public ub9(dc9 dc9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = dc9Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        dc9 dc9Var = this.b;
        switch (b) {
            case 0:
                yv7.f(dc9Var.b).d(new ub9(dc9Var, tLObject, (byte) 1));
                return;
            default:
                dc9Var.b(tLObject);
                return;
        }
    }
}

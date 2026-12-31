package defpackage;

import org.telegram.tgnet.TLObject;
public final class e89 implements Runnable {
    public final byte a;
    public final k89 b;
    public final TLObject c;

    public e89(k89 k89Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = k89Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        k89 k89Var = this.b;
        switch (b) {
            case 0:
                ws7.f(k89Var.b).d(new e89(k89Var, tLObject, (byte) 1));
                return;
            default:
                k89Var.b(tLObject);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLObject;
public final class v79 implements Runnable {
    public final byte a;
    public final f89 b;
    public final TLObject c;

    public v79(f89 f89Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = f89Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        f89 f89Var = this.b;
        switch (b) {
            case 0:
                nr7.f(f89Var.b).d(new v79(f89Var, tLObject, (byte) 1));
                return;
            default:
                f89Var.b(tLObject);
                return;
        }
    }
}

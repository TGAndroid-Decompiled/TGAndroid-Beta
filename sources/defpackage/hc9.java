package defpackage;

import org.telegram.tgnet.TLObject;
public final class hc9 implements Runnable {
    public final byte a;
    public final qc9 b;
    public final TLObject c;

    public hc9(qc9 qc9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = qc9Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        qc9 qc9Var = this.b;
        switch (b) {
            case 0:
                rv7.f(qc9Var.b).d(new hc9(qc9Var, tLObject, (byte) 1));
                return;
            default:
                qc9Var.b(tLObject);
                return;
        }
    }
}

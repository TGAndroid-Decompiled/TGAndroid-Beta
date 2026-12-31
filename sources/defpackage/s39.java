package defpackage;

import org.telegram.tgnet.TLRPC;
public final class s39 implements Runnable {
    public final byte a = 0;
    public final d49 b;

    public s39(d49 d49Var) {
        this.b = d49Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d49 d49Var = this.b;
        switch (b) {
            case 0:
                d49Var.e();
                return;
            default:
                d49Var.e();
                return;
        }
    }

    public s39(d49 d49Var, TLRPC.Document document) {
        this.b = d49Var;
    }
}

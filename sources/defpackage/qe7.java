package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qe7 implements Runnable {
    public final byte a;
    public final kg7 b;
    public final TLRPC.TL_error c;

    public qe7(kg7 kg7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = kg7Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        kg7 kg7Var = this.b;
        switch (b) {
            case 0:
                kg7Var.b(tL_error);
                return;
            default:
                kg7Var.b(tL_error);
                return;
        }
    }
}

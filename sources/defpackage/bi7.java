package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bi7 implements Runnable {
    public final byte a;
    public final yj7 b;
    public final TLRPC.TL_error c;

    public bi7(yj7 yj7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = yj7Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        yj7 yj7Var = this.b;
        switch (b) {
            case 0:
                yj7Var.b(tL_error);
                return;
            default:
                yj7Var.b(tL_error);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class eh7 implements Runnable {
    public final byte a;
    public final xi7 b;
    public final TLRPC.TL_error c;

    public eh7(xi7 xi7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                xi7Var.b(tL_error);
                return;
            default:
                xi7Var.b(tL_error);
                return;
        }
    }
}

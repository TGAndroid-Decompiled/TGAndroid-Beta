package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class cc7 implements Runnable {
    public final byte a;
    public final yg7 b;
    public final TLRPC.Updates c;
    public final boolean d;

    public cc7(yg7 yg7Var, TLRPC.Updates updates, boolean z, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = updates;
        this.d = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.X3(this.c, this.d);
                return;
            default:
                Utilities.d.c(new cc7(this.b, this.c, this.d, (byte) 0));
                return;
        }
    }
}

package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class ja7 implements Runnable {
    public final byte a;
    public final ef7 b;
    public final TLRPC.Updates c;
    public final boolean d;

    public ja7(ef7 ef7Var, TLRPC.Updates updates, boolean z, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = updates;
        this.d = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.Y3(this.c, this.d);
                return;
            default:
                Utilities.d.c(new ja7(this.b, this.c, this.d, (byte) 0));
                return;
        }
    }
}

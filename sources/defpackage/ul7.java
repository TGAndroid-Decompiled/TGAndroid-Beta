package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class ul7 implements Runnable {
    public final byte a;
    public final pq7 b;
    public final TLRPC.Updates c;
    public final boolean d;

    public ul7(pq7 pq7Var, TLRPC.Updates updates, boolean z, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = updates;
        this.d = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.d4(this.c, this.d);
                return;
            default:
                Utilities.d.b(new ul7(this.b, this.c, this.d, (byte) 0));
                return;
        }
    }
}

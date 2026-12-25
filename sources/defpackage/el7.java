package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class el7 implements Runnable {
    public final byte a;
    public final cq7 b;
    public final TLRPC.Updates c;
    public final boolean d;

    public el7(cq7 cq7Var, TLRPC.Updates updates, boolean z, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = updates;
        this.d = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.e4(this.c, this.d);
                return;
            default:
                Utilities.d.b(new el7(this.b, this.c, this.d, (byte) 0));
                return;
        }
    }
}

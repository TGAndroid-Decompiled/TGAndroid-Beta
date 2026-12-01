package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class kb7 implements Runnable {
    public final byte a;
    public final fg7 b;
    public final TLRPC.Updates c;
    public final boolean d;

    public kb7(fg7 fg7Var, TLRPC.Updates updates, boolean z, byte b) {
        this.a = b;
        this.b = fg7Var;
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
                Utilities.d.c(new kb7(this.b, this.c, this.d, (byte) 0));
                return;
        }
    }
}

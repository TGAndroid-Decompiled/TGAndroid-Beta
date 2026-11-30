package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class h97 implements Runnable {
    public final byte a;
    public final ce7 b;
    public final TLRPC.Updates c;
    public final boolean d;

    public h97(ce7 ce7Var, TLRPC.Updates updates, boolean z, byte b) {
        this.a = b;
        this.b = ce7Var;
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
                Utilities.d.c(new h97(this.b, this.c, this.d, (byte) 0));
                return;
        }
    }
}

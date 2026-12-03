package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class me7 implements Runnable {
    public final byte a;
    public final ah7 b;
    public final TLRPC.Updates c;
    public final boolean d;

    public me7(ah7 ah7Var, TLRPC.Updates updates, boolean z, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = updates;
        this.d = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.d.b(new me7(this.b, this.c, this.d, (byte) 1));
                return;
            default:
                this.b.Z3(this.c, this.d);
                return;
        }
    }
}

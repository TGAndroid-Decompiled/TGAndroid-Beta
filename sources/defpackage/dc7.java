package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class dc7 implements Runnable {
    public final byte a;
    public final zg7 b;
    public final TLRPC.Updates c;
    public final boolean d;

    public dc7(zg7 zg7Var, TLRPC.Updates updates, boolean z, byte b) {
        this.a = b;
        this.b = zg7Var;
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
                Utilities.d.c(new dc7(this.b, this.c, this.d, (byte) 0));
                return;
        }
    }
}

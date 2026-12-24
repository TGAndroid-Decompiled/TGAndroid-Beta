package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class tf7 implements Runnable {
    public final byte a;
    public final pk7 b;
    public final TLRPC.Updates c;
    public final boolean d;

    public tf7(pk7 pk7Var, TLRPC.Updates updates, boolean z, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = updates;
        this.d = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.b4(this.c, this.d);
                return;
            default:
                Utilities.d.b(new tf7(this.b, this.c, this.d, (byte) 0));
                return;
        }
    }
}

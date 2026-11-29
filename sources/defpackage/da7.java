package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class da7 implements Runnable {
    public final byte a;
    public final ye7 b;
    public final TLRPC.Updates c;
    public final boolean d;

    public da7(ye7 ye7Var, TLRPC.Updates updates, boolean z, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = updates;
        this.d = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.Z3(this.c, this.d);
                return;
            default:
                Utilities.d.c(new da7(this.b, this.c, this.d, (byte) 0));
                return;
        }
    }
}

package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class df7 implements Runnable {
    public final byte a;
    public final qh7 b;
    public final TLRPC.Updates c;
    public final boolean d;

    public df7(qh7 qh7Var, TLRPC.Updates updates, boolean z, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = updates;
        this.d = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.d.b(new df7(this.b, this.c, this.d, (byte) 1));
                return;
            default:
                this.b.Z3(this.c, this.d);
                return;
        }
    }
}

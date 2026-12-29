package defpackage;

import org.telegram.messenger.Utilities;
public final class cj7 implements Runnable {
    public final byte a;
    public final mk7 b;
    public final y1d c;
    public final boolean d;

    public cj7(mk7 mk7Var, y1d y1dVar, boolean z, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = y1dVar;
        this.d = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.d.b(new cj7(this.b, this.c, this.d, (byte) 1));
                return;
            default:
                this.b.d4(this.c, this.d);
                return;
        }
    }
}

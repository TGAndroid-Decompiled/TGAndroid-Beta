package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class av2 implements Runnable {
    public final byte a;
    public final int b;
    public final boolean c;
    public final int d;

    public av2(boolean z, int i, int i2) {
        this.a = (byte) 2;
        this.c = z;
        this.b = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean z = this.c;
                ConnectionsManager.w(this.b, this.d, z);
                return;
            case 1:
                boolean z2 = this.c;
                ConnectionsManager.q(this.b, this.d, z2);
                return;
            default:
                ConnectionsManager.d(this.b, this.d, this.c);
                return;
        }
    }

    public av2(int i, boolean z, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = z;
        this.d = i2;
    }
}

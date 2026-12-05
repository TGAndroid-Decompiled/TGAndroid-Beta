package defpackage;

import java.nio.ByteBuffer;
public abstract class ipb {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public ipb() {
        if (lif.F == null) {
            lif.F = new lif((byte) 28);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}

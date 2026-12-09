package defpackage;

import java.nio.ByteBuffer;
public abstract class mqb {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public mqb() {
        if (kjf.F == null) {
            kjf.F = new kjf((byte) 28);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}

package defpackage;

import java.nio.ByteBuffer;
public abstract class vnb {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public vnb() {
        if (wgf.F == null) {
            wgf.F = new wgf((byte) 28);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}

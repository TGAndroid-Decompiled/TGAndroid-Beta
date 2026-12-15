package defpackage;

import java.nio.ByteBuffer;
public abstract class hsb {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public hsb() {
        if (ilf.F == null) {
            ilf.F = new ilf((byte) 28);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}

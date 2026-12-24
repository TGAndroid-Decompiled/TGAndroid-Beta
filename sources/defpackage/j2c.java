package defpackage;

import java.nio.ByteBuffer;
public abstract class j2c {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public j2c() {
        if (wuf.J == null) {
            wuf.J = new wuf((byte) 29);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}

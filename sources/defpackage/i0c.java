package defpackage;

import java.nio.ByteBuffer;
public abstract class i0c {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public i0c() {
        if (jsf.J == null) {
            jsf.J = new jsf((byte) 29);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}

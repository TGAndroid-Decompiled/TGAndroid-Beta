package defpackage;

import java.nio.ByteBuffer;
public abstract class d1c {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public d1c() {
        if (ntf.J == null) {
            ntf.J = new ntf((byte) 29);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}

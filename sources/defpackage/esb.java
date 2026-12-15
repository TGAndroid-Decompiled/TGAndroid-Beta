package defpackage;

import java.nio.ByteBuffer;
public abstract class esb {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public esb() {
        if (glf.F == null) {
            glf.F = new glf((byte) 28);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}

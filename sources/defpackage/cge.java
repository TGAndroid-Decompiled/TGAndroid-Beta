package defpackage;

import java.nio.ByteBuffer;
public abstract class cge {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public cge() {
        if (wki.I == null) {
            wki.I = new wki((byte) 29);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}

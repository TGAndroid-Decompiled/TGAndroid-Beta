package defpackage;

import java.nio.ByteBuffer;
public abstract class bnb {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public bnb() {
        if (wff.F == null) {
            wff.F = new wff((byte) 28);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}

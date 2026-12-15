package defpackage;

import java.nio.ByteBuffer;
public abstract class asb {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public asb() {
        if (elf.F == null) {
            elf.F = new elf((byte) 28);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}

package defpackage;
public final class u3b extends rcc {
    public final short c;
    public final short d;

    public u3b(rcc rccVar, int i, int i2) {
        super(rccVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override
    public final void a(ll0 ll0Var, byte[] bArr) {
        ll0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}

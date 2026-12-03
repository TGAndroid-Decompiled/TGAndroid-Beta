package defpackage;
public final class ura extends vzb {
    public final short c;
    public final short d;

    public ura(vzb vzbVar, int i, int i2) {
        super(vzbVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override
    public final void a(ok0 ok0Var, byte[] bArr) {
        ok0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}

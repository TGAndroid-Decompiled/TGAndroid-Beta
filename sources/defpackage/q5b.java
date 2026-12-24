package defpackage;
public final class q5b extends xec {
    public final short c;
    public final short d;

    public q5b(xec xecVar, int i, int i2) {
        super(xecVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override
    public final void a(lm0 lm0Var, byte[] bArr) {
        lm0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}

package defpackage;
public final class r4b extends ndc {
    public final short c;
    public final short d;

    public r4b(ndc ndcVar, int i, int i2) {
        super(ndcVar);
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

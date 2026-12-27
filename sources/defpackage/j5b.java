package defpackage;
public final class j5b extends ayd {
    public final short c;
    public final short d;

    public j5b(ayd aydVar, int i, int i2) {
        super(aydVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override
    public final void a(im0 im0Var, byte[] bArr) {
        im0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}

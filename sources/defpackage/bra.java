package defpackage;
public final class bra extends yyb {
    public final short c;
    public final short d;

    public bra(yyb yybVar, int i, int i2) {
        super(yybVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override
    public final void a(bk0 bk0Var, byte[] bArr) {
        bk0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}

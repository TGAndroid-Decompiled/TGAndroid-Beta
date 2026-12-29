package defpackage;
public final class cwa extends cse {
    public final short c;
    public final short d;

    public cwa(cse cseVar, int i, int i2) {
        super(cseVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override
    public final void a(nl0 nl0Var, byte[] bArr) {
        nl0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}

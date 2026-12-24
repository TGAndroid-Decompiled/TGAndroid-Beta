package defpackage;
public final class hde extends cee {
    public final int d;

    public hde(int i, byte[] bArr) {
        super(bArr);
        cee.k(0, i, bArr.length);
        this.d = i;
    }

    @Override
    public final byte c(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(nu9.k(i, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(o40.i(i, i2, "Index > length: ", ", "));
        }
        return this.b[i];
    }

    @Override
    public final byte i(int i) {
        return this.b[i];
    }

    @Override
    public final int j() {
        return this.d;
    }
}

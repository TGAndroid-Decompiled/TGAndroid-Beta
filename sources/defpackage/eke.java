package defpackage;
public final class eke extends ale {
    public final int d;

    public eke(int i, byte[] bArr) {
        super(bArr);
        ale.k(0, i, bArr.length);
        this.d = i;
    }

    @Override
    public final byte f(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(le9.l(i, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(y40.h(i, i2, "Index > length: ", ", "));
        }
        return this.b[i];
    }

    @Override
    public final byte g(int i) {
        return this.b[i];
    }

    @Override
    public final int j() {
        return this.d;
    }
}

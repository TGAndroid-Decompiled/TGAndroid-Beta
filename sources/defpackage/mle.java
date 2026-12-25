package defpackage;
public final class mle extends gme {
    public final int d;

    public mle(int i, byte[] bArr) {
        super(bArr);
        gme.k(0, i, bArr.length);
        this.d = i;
    }

    @Override
    public final byte c(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(bxb.i(i, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(y50.h(i, i2, "Index > length: ", ", "));
        }
        return this.b[i];
    }

    @Override
    public final byte g(int i) {
        return this.b[i];
    }

    @Override
    public final int h() {
        return this.d;
    }
}

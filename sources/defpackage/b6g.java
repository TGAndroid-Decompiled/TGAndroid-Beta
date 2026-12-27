package defpackage;
public final class b6g extends v6g {
    public final int d;

    public b6g(int i, byte[] bArr) {
        super(bArr);
        v6g.k(0, i, bArr.length);
        this.d = i;
    }

    @Override
    public final byte c(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(ayb.i(i, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(w50.h(i, i2, "Index > length: ", ", "));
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

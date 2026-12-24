package defpackage;
public final class ume extends pne {
    public final int d;

    public ume(int i, byte[] bArr) {
        super(bArr);
        pne.k(0, i, bArr.length);
        this.d = i;
    }

    @Override
    public final byte c(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(dg9.m(i, "Index < 0: "));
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

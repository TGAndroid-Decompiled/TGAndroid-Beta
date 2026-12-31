package defpackage;
public final class q7h extends l8h {
    public final int d;

    public q7h(int i, byte[] bArr) {
        super(bArr);
        l8h.k(0, i, bArr.length);
        this.d = i;
    }

    @Override
    public final byte c(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(loa.k(i, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(c50.h(i, i2, "Index > length: ", ", "));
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

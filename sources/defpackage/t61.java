package defpackage;
public final class t61 extends v61 {
    public final int e;
    public final int f;

    public t61(byte[] bArr, int i, int i2) {
        super(bArr);
        v61.g(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override
    public final byte c(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(loa.k(i, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(c50.h(i, i2, "Index > length: ", ", "));
        }
        return this.b[this.e + i];
    }

    @Override
    public final void k(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override
    public final int l() {
        return this.e;
    }

    @Override
    public final byte m(int i) {
        return this.b[this.e + i];
    }

    @Override
    public final int size() {
        return this.f;
    }
}

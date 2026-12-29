package defpackage;
public final class ufh extends lgh {
    public final int d;
    public final int e;

    public ufh(byte[] bArr, int i, int i2) {
        super(bArr);
        lgh.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override
    public final byte c(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(mob.j(i, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(h50.h(i, i2, "Index > length: ", ", "));
        }
        return this.b[this.d + i];
    }

    @Override
    public final byte g(int i) {
        return this.b[this.d + i];
    }

    @Override
    public final int h() {
        return this.d;
    }

    @Override
    public final int k() {
        return this.e;
    }

    @Override
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}

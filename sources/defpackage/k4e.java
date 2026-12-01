package defpackage;
public final class k4e extends f5e {
    public final int d;

    public k4e(int i, byte[] bArr) {
        super(bArr);
        f5e.k(0, i, bArr.length);
        this.d = i;
    }

    @Override
    public final byte h(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(jm9.j(i, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(m00.h(i, i2, "Index > length: ", ", "));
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

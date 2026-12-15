package defpackage;
public final class v9e extends qae {
    public final int d;

    public v9e(int i, byte[] bArr) {
        super(bArr);
        qae.k(0, i, bArr.length);
        this.d = i;
    }

    @Override
    public final byte h(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(ps9.j(i, "Index < 0: "));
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

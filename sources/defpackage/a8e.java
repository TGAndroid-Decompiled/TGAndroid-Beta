package defpackage;
public final class a8e extends v8e {
    public final int d;

    public a8e(int i, byte[] bArr) {
        super(bArr);
        v8e.k(0, i, bArr.length);
        this.d = i;
    }

    @Override
    public final byte h(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(op9.k(i, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(k10.h(i, i2, "Index > length: ", ", "));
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

package defpackage;
public final class t3g extends x3g {
    @Override
    public final byte f(int i) {
        if (((47 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(le9.l(i, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(nk4.p(i, "Index > length: ", ", 47"));
        }
        return this.b[i];
    }

    @Override
    public final byte g(int i) {
        return this.b[i];
    }

    @Override
    public final int j() {
        return 47;
    }
}

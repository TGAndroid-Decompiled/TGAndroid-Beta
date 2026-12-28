package defpackage;
public final class tfi extends xfi {
    @Override
    public final byte c(int i) {
        if (((47 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(emb.j(i, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(rh4.p(i, "Index > length: ", ", 47"));
        }
        return this.b[i];
    }

    @Override
    public final byte g(int i) {
        return this.b[i];
    }

    @Override
    public final int h() {
        return 47;
    }
}

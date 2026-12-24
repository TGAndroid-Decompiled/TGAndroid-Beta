package defpackage;
public final class f6g extends j6g {
    @Override
    public final byte c(int i) {
        if (((47 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(dg9.m(i, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(rl4.p(i, "Index > length: ", ", 47"));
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

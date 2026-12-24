package defpackage;

import java.util.Arrays;
public final class rkf extends kff {
    public final byte[] c;

    public rkf(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override
    public final byte[] T() {
        return this.c;
    }
}

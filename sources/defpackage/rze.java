package defpackage;

import java.util.Arrays;
public final class rze extends kue {
    public final byte[] c;

    public rze(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override
    public final byte[] T() {
        return this.c;
    }
}

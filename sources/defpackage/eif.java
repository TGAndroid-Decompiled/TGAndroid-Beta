package defpackage;

import java.util.Arrays;
public final class eif extends xcf {
    public final byte[] c;

    public eif(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override
    public final byte[] T() {
        return this.c;
    }
}

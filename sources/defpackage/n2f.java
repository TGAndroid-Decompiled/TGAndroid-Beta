package defpackage;

import java.util.Arrays;
public final class n2f extends gxe {
    public final byte[] c;

    public n2f(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override
    public final byte[] T() {
        return this.c;
    }
}

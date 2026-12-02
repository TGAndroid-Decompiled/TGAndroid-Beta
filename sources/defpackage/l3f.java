package defpackage;

import java.util.Arrays;
public final class l3f extends eye {
    public final byte[] c;

    public l3f(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override
    public final byte[] T() {
        return this.c;
    }
}

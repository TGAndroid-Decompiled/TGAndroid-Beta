package defpackage;

import java.util.Arrays;
public final class v7f extends o2f {
    public final byte[] c;

    public v7f(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override
    public final byte[] T() {
        return this.c;
    }
}

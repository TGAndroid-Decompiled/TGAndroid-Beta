package defpackage;

import java.util.Arrays;
public final class euh extends xoh {
    public final byte[] c;

    public euh(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override
    public final byte[] T() {
        return this.c;
    }
}

package defpackage;

import java.util.Arrays;
public final class k3f extends dye {
    public final byte[] c;

    public k3f(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override
    public final byte[] T() {
        return this.c;
    }
}

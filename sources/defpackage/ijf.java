package defpackage;

import java.util.Arrays;
public final class ijf extends bef {
    public final byte[] c;

    public ijf(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override
    public final byte[] T() {
        return this.c;
    }
}

package defpackage;

import java.util.Arrays;
public final class m2f extends fxe {
    public final byte[] c;

    public m2f(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override
    public final byte[] T() {
        return this.c;
    }
}

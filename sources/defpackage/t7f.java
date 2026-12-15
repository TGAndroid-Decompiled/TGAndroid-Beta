package defpackage;

import java.util.Arrays;
public final class t7f extends m2f {
    public final byte[] c;

    public t7f(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override
    public final byte[] T() {
        return this.c;
    }
}

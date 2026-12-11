package defpackage;

import java.util.Arrays;
public final class q5f extends j0f {
    public final byte[] c;

    public q5f(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override
    public final byte[] T() {
        return this.c;
    }
}

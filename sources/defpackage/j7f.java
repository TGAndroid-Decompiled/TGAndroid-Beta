package defpackage;

import java.util.Arrays;
public final class j7f extends c2f {
    public final byte[] c;

    public j7f(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override
    public final byte[] T() {
        return this.c;
    }
}

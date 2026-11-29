package defpackage;

import java.util.Arrays;
public final class d0f extends wue {
    public final byte[] c;

    public d0f(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override
    public final byte[] T() {
        return this.c;
    }
}

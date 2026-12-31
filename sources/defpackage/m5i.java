package defpackage;

import java.util.Arrays;
public final class m5i extends f0i {
    public final byte[] c;

    public m5i(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override
    public final byte[] T() {
        return this.c;
    }
}

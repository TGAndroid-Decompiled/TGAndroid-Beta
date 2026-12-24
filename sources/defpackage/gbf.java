package defpackage;

import java.util.Arrays;
public final class gbf extends z5f {
    public final byte[] c;

    public gbf(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override
    public final byte[] T() {
        return this.c;
    }
}

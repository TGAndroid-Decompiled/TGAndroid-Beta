package defpackage;

import java.util.Arrays;
public final class vb0 extends sa4 {
    public final byte[] a;
    public final byte[] b;

    public vb0(byte[] bArr, byte[] bArr2) {
        this.a = bArr;
        this.b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sa4) {
            sa4 sa4Var = (sa4) obj;
            boolean z = sa4Var instanceof vb0;
            if (Arrays.equals(this.a, ((vb0) sa4Var).a)) {
                if (Arrays.equals(this.b, ((vb0) sa4Var).b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.a) + ", encryptedBlob=" + Arrays.toString(this.b) + "}";
    }
}

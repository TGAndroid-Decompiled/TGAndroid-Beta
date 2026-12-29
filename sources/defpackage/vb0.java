package defpackage;

import java.util.Arrays;
public final class vb0 extends ta4 {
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
        if (obj instanceof ta4) {
            ta4 ta4Var = (ta4) obj;
            boolean z = ta4Var instanceof vb0;
            if (Arrays.equals(this.a, ((vb0) ta4Var).a)) {
                if (Arrays.equals(this.b, ((vb0) ta4Var).b)) {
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

package defpackage;

import java.util.Arrays;
public final class bb0 extends n94 {
    public final byte[] a;
    public final byte[] b;

    public bb0(byte[] bArr, byte[] bArr2) {
        this.a = bArr;
        this.b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n94) {
            n94 n94Var = (n94) obj;
            boolean z = n94Var instanceof bb0;
            if (Arrays.equals(this.a, ((bb0) n94Var).a)) {
                if (Arrays.equals(this.b, ((bb0) n94Var).b)) {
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

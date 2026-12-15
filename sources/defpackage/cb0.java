package defpackage;

import java.util.Arrays;
public final class cb0 extends ea4 {
    public final byte[] a;
    public final byte[] b;

    public cb0(byte[] bArr, byte[] bArr2) {
        this.a = bArr;
        this.b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ea4) {
            ea4 ea4Var = (ea4) obj;
            boolean z = ea4Var instanceof cb0;
            if (Arrays.equals(this.a, ((cb0) ea4Var).a)) {
                if (Arrays.equals(this.b, ((cb0) ea4Var).b)) {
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

package defpackage;

import java.util.Arrays;
public final class cb0 extends da4 {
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
        if (obj instanceof da4) {
            da4 da4Var = (da4) obj;
            boolean z = da4Var instanceof cb0;
            if (Arrays.equals(this.a, ((cb0) da4Var).a)) {
                if (Arrays.equals(this.b, ((cb0) da4Var).b)) {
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

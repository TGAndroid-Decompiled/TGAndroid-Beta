package defpackage;

import java.util.Arrays;
public final class lc0 extends he4 {
    public final byte[] a;
    public final byte[] b;

    public lc0(byte[] bArr, byte[] bArr2) {
        this.a = bArr;
        this.b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof he4) {
            he4 he4Var = (he4) obj;
            boolean z = he4Var instanceof lc0;
            if (Arrays.equals(this.a, ((lc0) he4Var).a)) {
                if (Arrays.equals(this.b, ((lc0) he4Var).b)) {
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

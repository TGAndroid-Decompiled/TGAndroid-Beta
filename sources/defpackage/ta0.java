package defpackage;

import java.util.Arrays;
public final class ta0 extends i84 {
    public final byte[] a;
    public final byte[] b;

    public ta0(byte[] bArr, byte[] bArr2) {
        this.a = bArr;
        this.b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i84) {
            i84 i84Var = (i84) obj;
            boolean z = i84Var instanceof ta0;
            if (Arrays.equals(this.a, ((ta0) i84Var).a)) {
                if (Arrays.equals(this.b, ((ta0) i84Var).b)) {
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

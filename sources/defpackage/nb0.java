package defpackage;

import java.util.Arrays;
public final class nb0 extends jd4 {
    public final byte[] a;
    public final byte[] b;

    public nb0(byte[] bArr, byte[] bArr2) {
        this.a = bArr;
        this.b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jd4) {
            jd4 jd4Var = (jd4) obj;
            boolean z = jd4Var instanceof nb0;
            if (Arrays.equals(this.a, ((nb0) jd4Var).a)) {
                if (Arrays.equals(this.b, ((nb0) jd4Var).b)) {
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

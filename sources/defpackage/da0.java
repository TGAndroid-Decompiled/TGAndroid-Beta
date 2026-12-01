package defpackage;

import java.util.Arrays;
public final class da0 extends m84 {
    public final byte[] a;
    public final byte[] b;

    public da0(byte[] bArr, byte[] bArr2) {
        this.a = bArr;
        this.b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m84) {
            m84 m84Var = (m84) obj;
            boolean z = m84Var instanceof da0;
            if (Arrays.equals(this.a, ((da0) m84Var).a)) {
                if (Arrays.equals(this.b, ((da0) m84Var).b)) {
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

package defpackage;

import java.util.Arrays;
public final class qa0 extends g94 {
    public final byte[] a;
    public final byte[] b;

    public qa0(byte[] bArr, byte[] bArr2) {
        this.a = bArr;
        this.b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g94) {
            g94 g94Var = (g94) obj;
            boolean z = g94Var instanceof qa0;
            if (Arrays.equals(this.a, ((qa0) g94Var).a)) {
                if (Arrays.equals(this.b, ((qa0) g94Var).b)) {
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

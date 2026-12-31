package defpackage;

import java.util.Arrays;
public final class qb0 extends s84 {
    public final byte[] a;
    public final byte[] b;

    public qb0(byte[] bArr, byte[] bArr2) {
        this.a = bArr;
        this.b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s84) {
            s84 s84Var = (s84) obj;
            boolean z = s84Var instanceof qb0;
            if (Arrays.equals(this.a, ((qb0) s84Var).a)) {
                if (Arrays.equals(this.b, ((qb0) s84Var).b)) {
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

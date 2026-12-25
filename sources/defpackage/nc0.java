package defpackage;

import java.util.Arrays;
public final class nc0 extends me4 {
    public final byte[] a;
    public final byte[] b;

    public nc0(byte[] bArr, byte[] bArr2) {
        this.a = bArr;
        this.b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof me4) {
            me4 me4Var = (me4) obj;
            boolean z = me4Var instanceof nc0;
            if (Arrays.equals(this.a, ((nc0) me4Var).a)) {
                if (Arrays.equals(this.b, ((nc0) me4Var).b)) {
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

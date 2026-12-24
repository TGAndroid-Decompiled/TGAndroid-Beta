package defpackage;

import java.util.Arrays;
public final class nc0 extends oe4 {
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
        if (obj instanceof oe4) {
            oe4 oe4Var = (oe4) obj;
            boolean z = oe4Var instanceof nc0;
            if (Arrays.equals(this.a, ((nc0) oe4Var).a)) {
                if (Arrays.equals(this.b, ((nc0) oe4Var).b)) {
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

package defpackage;

import java.util.Arrays;
public final class t54 {
    public final x54 a;
    public final byte[] b;

    public t54(x54 x54Var, byte[] bArr) {
        if (x54Var != null) {
            if (bArr != null) {
                this.a = x54Var;
                this.b = bArr;
                return;
            }
            t8d.i("bytes is null");
            throw null;
        }
        t8d.i("encoding is null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t54)) {
            return false;
        }
        t54 t54Var = (t54) obj;
        if (!this.a.equals(t54Var.a)) {
            return false;
        }
        return Arrays.equals(this.b, t54Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

package defpackage;

import java.util.Arrays;
public final class n54 {
    public final r54 a;
    public final byte[] b;

    public n54(r54 r54Var, byte[] bArr) {
        if (r54Var != null) {
            if (bArr != null) {
                this.a = r54Var;
                this.b = bArr;
                return;
            }
            h7d.j("bytes is null");
            throw null;
        }
        h7d.j("encoding is null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n54)) {
            return false;
        }
        n54 n54Var = (n54) obj;
        if (!this.a.equals(n54Var.a)) {
            return false;
        }
        return Arrays.equals(this.b, n54Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

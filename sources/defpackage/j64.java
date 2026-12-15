package defpackage;

import java.util.Arrays;
public final class j64 {
    public final n64 a;
    public final byte[] b;

    public j64(n64 n64Var, byte[] bArr) {
        if (n64Var != null) {
            if (bArr != null) {
                this.a = n64Var;
                this.b = bArr;
                return;
            }
            xad.f("bytes is null");
            throw null;
        }
        xad.f("encoding is null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j64)) {
            return false;
        }
        j64 j64Var = (j64) obj;
        if (!this.a.equals(j64Var.a)) {
            return false;
        }
        return Arrays.equals(this.b, j64Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

package defpackage;

import java.util.Arrays;
public final class h64 {
    public final l64 a;
    public final byte[] b;

    public h64(l64 l64Var, byte[] bArr) {
        if (l64Var != null) {
            if (bArr != null) {
                this.a = l64Var;
                this.b = bArr;
                return;
            }
            oad.f("bytes is null");
            throw null;
        }
        oad.f("encoding is null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h64)) {
            return false;
        }
        h64 h64Var = (h64) obj;
        if (!this.a.equals(h64Var.a)) {
            return false;
        }
        return Arrays.equals(this.b, h64Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

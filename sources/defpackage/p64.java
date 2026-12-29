package defpackage;

import java.util.Arrays;
public final class p64 {
    public final w64 a;
    public final byte[] b;

    public p64(w64 w64Var, byte[] bArr) {
        if (w64Var != null) {
            if (bArr != null) {
                this.a = w64Var;
                this.b = bArr;
                return;
            }
            i3g.j("bytes is null");
            throw null;
        }
        i3g.j("encoding is null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p64)) {
            return false;
        }
        p64 p64Var = (p64) obj;
        if (!this.a.equals(p64Var.a)) {
            return false;
        }
        return Arrays.equals(this.b, p64Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

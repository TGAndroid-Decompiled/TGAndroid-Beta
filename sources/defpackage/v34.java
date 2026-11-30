package defpackage;

import java.util.Arrays;
public final class v34 {
    public final z34 a;
    public final byte[] b;

    public v34(z34 z34Var, byte[] bArr) {
        if (z34Var != null) {
            if (bArr != null) {
                this.a = z34Var;
                this.b = bArr;
                return;
            }
            p4d.j("bytes is null");
            throw null;
        }
        p4d.j("encoding is null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v34)) {
            return false;
        }
        v34 v34Var = (v34) obj;
        if (!this.a.equals(v34Var.a)) {
            return false;
        }
        return Arrays.equals(this.b, v34Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

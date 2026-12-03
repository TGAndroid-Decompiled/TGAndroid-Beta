package defpackage;

import java.util.Arrays;
public final class m54 {
    public final q54 a;
    public final byte[] b;

    public m54(q54 q54Var, byte[] bArr) {
        if (q54Var != null) {
            if (bArr != null) {
                this.a = q54Var;
                this.b = bArr;
                return;
            }
            g7d.j("bytes is null");
            throw null;
        }
        g7d.j("encoding is null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m54)) {
            return false;
        }
        m54 m54Var = (m54) obj;
        if (!this.a.equals(m54Var.a)) {
            return false;
        }
        return Arrays.equals(this.b, m54Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

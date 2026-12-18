package defpackage;

import java.util.Arrays;
public final class d94 {
    public final k94 a;
    public final byte[] b;

    public d94(k94 k94Var, byte[] bArr) {
        if (k94Var != null) {
            if (bArr != null) {
                this.a = k94Var;
                this.b = bArr;
                return;
            }
            ild.c("bytes is null");
            throw null;
        }
        ild.c("encoding is null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d94)) {
            return false;
        }
        d94 d94Var = (d94) obj;
        if (!this.a.equals(d94Var.a)) {
            return false;
        }
        return Arrays.equals(this.b, d94Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

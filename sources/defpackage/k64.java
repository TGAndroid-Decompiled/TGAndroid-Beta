package defpackage;

import java.util.Arrays;
public final class k64 {
    public final o64 a;
    public final byte[] b;

    public k64(o64 o64Var, byte[] bArr) {
        if (o64Var != null) {
            if (bArr != null) {
                this.a = o64Var;
                this.b = bArr;
                return;
            }
            bbd.f("bytes is null");
            throw null;
        }
        bbd.f("encoding is null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k64)) {
            return false;
        }
        k64 k64Var = (k64) obj;
        if (!this.a.equals(k64Var.a)) {
            return false;
        }
        return Arrays.equals(this.b, k64Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

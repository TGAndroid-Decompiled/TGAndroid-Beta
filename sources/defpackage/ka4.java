package defpackage;

import java.util.Arrays;
public final class ka4 {
    public final ra4 a;
    public final byte[] b;

    public ka4(ra4 ra4Var, byte[] bArr) {
        if (ra4Var != null) {
            if (bArr != null) {
                this.a = ra4Var;
                this.b = bArr;
                return;
            }
            uod.j("bytes is null");
            throw null;
        }
        uod.j("encoding is null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ka4)) {
            return false;
        }
        ka4 ka4Var = (ka4) obj;
        if (!this.a.equals(ka4Var.a)) {
            return false;
        }
        return Arrays.equals(this.b, ka4Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

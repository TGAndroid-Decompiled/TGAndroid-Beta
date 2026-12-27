package defpackage;

import java.util.Arrays;
public final class ea4 {
    public final la4 a;
    public final byte[] b;

    public ea4(la4 la4Var, byte[] bArr) {
        if (la4Var != null) {
            if (bArr != null) {
                this.a = la4Var;
                this.b = bArr;
                return;
            }
            yaf.i("bytes is null");
            throw null;
        }
        yaf.i("encoding is null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ea4)) {
            return false;
        }
        ea4 ea4Var = (ea4) obj;
        if (!this.a.equals(ea4Var.a)) {
            return false;
        }
        return Arrays.equals(this.b, ea4Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

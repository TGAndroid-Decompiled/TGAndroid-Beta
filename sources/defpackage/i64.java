package defpackage;

import java.util.Arrays;
public final class i64 {
    public final m64 a;
    public final byte[] b;

    public i64(m64 m64Var, byte[] bArr) {
        if (m64Var != null) {
            if (bArr != null) {
                this.a = m64Var;
                this.b = bArr;
                return;
            }
            hed.e("bytes is null");
            throw null;
        }
        hed.e("encoding is null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i64)) {
            return false;
        }
        i64 i64Var = (i64) obj;
        if (!this.a.equals(i64Var.a)) {
            return false;
        }
        return Arrays.equals(this.b, i64Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

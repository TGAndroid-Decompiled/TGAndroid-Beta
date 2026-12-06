package defpackage;

import java.util.Arrays;
public final class r54 {
    public final v54 a;
    public final byte[] b;

    public r54(v54 v54Var, byte[] bArr) {
        if (v54Var != null) {
            if (bArr != null) {
                this.a = v54Var;
                this.b = bArr;
                return;
            }
            i8d.i("bytes is null");
            throw null;
        }
        i8d.i("encoding is null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r54)) {
            return false;
        }
        r54 r54Var = (r54) obj;
        if (!this.a.equals(r54Var.a)) {
            return false;
        }
        return Arrays.equals(this.b, r54Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

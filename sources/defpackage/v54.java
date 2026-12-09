package defpackage;

import java.util.Arrays;
public final class v54 {
    public final z54 a;
    public final byte[] b;

    public v54(z54 z54Var, byte[] bArr) {
        if (z54Var != null) {
            if (bArr != null) {
                this.a = z54Var;
                this.b = bArr;
                return;
            }
            c9d.i("bytes is null");
            throw null;
        }
        c9d.i("encoding is null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v54)) {
            return false;
        }
        v54 v54Var = (v54) obj;
        if (!this.a.equals(v54Var.a)) {
            return false;
        }
        return Arrays.equals(this.b, v54Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

package defpackage;

import java.util.Arrays;
public final class r44 {
    public final y44 a;
    public final byte[] b;

    public r44(y44 y44Var, byte[] bArr) {
        if (y44Var != null) {
            if (bArr != null) {
                this.a = y44Var;
                this.b = bArr;
                return;
            }
            scg.i("bytes is null");
            throw null;
        }
        scg.i("encoding is null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r44)) {
            return false;
        }
        r44 r44Var = (r44) obj;
        if (!this.a.equals(r44Var.a)) {
            return false;
        }
        return Arrays.equals(this.b, r44Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

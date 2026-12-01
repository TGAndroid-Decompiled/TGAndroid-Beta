package defpackage;

import java.util.Arrays;
public final class s44 {
    public final w44 a;
    public final byte[] b;

    public s44(w44 w44Var, byte[] bArr) {
        if (w44Var != null) {
            if (bArr != null) {
                this.a = w44Var;
                this.b = bArr;
                return;
            }
            s5d.j("bytes is null");
            throw null;
        }
        s5d.j("encoding is null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s44)) {
            return false;
        }
        s44 s44Var = (s44) obj;
        if (!this.a.equals(s44Var.a)) {
            return false;
        }
        return Arrays.equals(this.b, s44Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

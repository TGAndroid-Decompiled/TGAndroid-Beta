package defpackage;

import java.util.Arrays;
public final class s34 {
    public final w34 a;
    public final byte[] b;

    public s34(w34 w34Var, byte[] bArr) {
        if (w34Var != null) {
            if (bArr != null) {
                this.a = w34Var;
                this.b = bArr;
                return;
            }
            m6d.h("bytes is null");
            throw null;
        }
        m6d.h("encoding is null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s34)) {
            return false;
        }
        s34 s34Var = (s34) obj;
        if (!this.a.equals(s34Var.a)) {
            return false;
        }
        return Arrays.equals(this.b, s34Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

package defpackage;

import java.util.Arrays;
public final class o44 {
    public final s44 a;
    public final byte[] b;

    public o44(s44 s44Var, byte[] bArr) {
        if (s44Var != null) {
            if (bArr != null) {
                this.a = s44Var;
                this.b = bArr;
                return;
            }
            w3d.j("bytes is null");
            throw null;
        }
        w3d.j("encoding is null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o44)) {
            return false;
        }
        o44 o44Var = (o44) obj;
        if (!this.a.equals(o44Var.a)) {
            return false;
        }
        return Arrays.equals(this.b, o44Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

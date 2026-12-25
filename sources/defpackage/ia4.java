package defpackage;

import java.util.Arrays;
public final class ia4 {
    public final pa4 a;
    public final byte[] b;

    public ia4(pa4 pa4Var, byte[] bArr) {
        if (pa4Var != null) {
            if (bArr != null) {
                this.a = pa4Var;
                this.b = bArr;
                return;
            }
            pod.j("bytes is null");
            throw null;
        }
        pod.j("encoding is null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ia4)) {
            return false;
        }
        ia4 ia4Var = (ia4) obj;
        if (!this.a.equals(ia4Var.a)) {
            return false;
        }
        return Arrays.equals(this.b, ia4Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

package defpackage;

import java.util.Arrays;
public final class o64 {
    public final v64 a;
    public final byte[] b;

    public o64(v64 v64Var, byte[] bArr) {
        if (v64Var != null) {
            if (bArr != null) {
                this.a = v64Var;
                this.b = bArr;
                return;
            }
            i1g.h("bytes is null");
            throw null;
        }
        i1g.h("encoding is null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o64)) {
            return false;
        }
        o64 o64Var = (o64) obj;
        if (!this.a.equals(o64Var.a)) {
            return false;
        }
        return Arrays.equals(this.b, o64Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

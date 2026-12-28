package defpackage;

import java.util.Arrays;
public final class gs5 implements hm7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public gs5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override
    public final dt4 a() {
        return null;
    }

    @Override
    public final void b(tz6 tz6Var) {
        String str = this.b;
        if (str != null) {
            tz6Var.a = str;
        }
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && gs5.class == obj.getClass()) {
            return Arrays.equals(this.a, ((gs5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return emb.k(emb.n("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}

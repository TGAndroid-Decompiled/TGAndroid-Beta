package defpackage;

import java.util.Arrays;
public final class cs5 implements im7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public cs5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override
    public final hs4 a() {
        return null;
    }

    @Override
    public final void b(qz6 qz6Var) {
        String str = this.b;
        if (str != null) {
            qz6Var.a = str;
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
        if (obj != null && cs5.class == obj.getClass()) {
            return Arrays.equals(this.a, ((cs5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return ps9.k(j4c.l("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}

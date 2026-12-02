package defpackage;

import java.util.Arrays;
public final class np5 implements yj7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public np5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override
    public final dr4 a() {
        return null;
    }

    @Override
    public final void b(ix6 ix6Var) {
        String str = this.b;
        if (str != null) {
            ix6Var.a = str;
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
        if (obj != null && np5.class == obj.getClass()) {
            return Arrays.equals(this.a, ((np5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return dn9.l(utb.l("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}

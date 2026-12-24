package defpackage;

import java.util.Arrays;
public final class qs5 implements nn7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public qs5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override
    public final is4 a() {
        return null;
    }

    @Override
    public final void b(v07 v07Var) {
        String str = this.b;
        if (str != null) {
            v07Var.a = str;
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
        if (obj != null && qs5.class == obj.getClass()) {
            return Arrays.equals(this.a, ((qs5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return nu9.l(m0c.l("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}

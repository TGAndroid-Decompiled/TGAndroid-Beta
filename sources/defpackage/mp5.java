package defpackage;

import java.util.Arrays;
public final class mp5 implements xj7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public mp5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override
    public final cr4 a() {
        return null;
    }

    @Override
    public final void b(hx6 hx6Var) {
        String str = this.b;
        if (str != null) {
            hx6Var.a = str;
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
        if (obj != null && mp5.class == obj.getClass()) {
            return Arrays.equals(this.a, ((mp5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return cn9.l(ttb.l("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}

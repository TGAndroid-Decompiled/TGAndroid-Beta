package defpackage;

import java.util.Arrays;
public final class gr5 implements vl7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public gr5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override
    public final ur4 a() {
        return null;
    }

    @Override
    public final void b(ez6 ez6Var) {
        String str = this.b;
        if (str != null) {
            ez6Var.a = str;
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
        if (obj != null && gr5.class == obj.getClass()) {
            return Arrays.equals(this.a, ((gr5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return op9.l(kwb.l("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}

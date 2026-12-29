package defpackage;

import java.util.Arrays;
public final class is5 implements mn7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public is5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override
    public final et4 a() {
        return null;
    }

    @Override
    public final void b(a17 a17Var) {
        String str = this.b;
        if (str != null) {
            a17Var.a = str;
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
        if (obj != null && is5.class == obj.getClass()) {
            return Arrays.equals(this.a, ((is5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return mob.k(mob.n("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}

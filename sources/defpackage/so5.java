package defpackage;

import java.util.Arrays;
public final class so5 implements dj7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public so5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override
    public final jq4 a() {
        return null;
    }

    @Override
    public final void b(ow6 ow6Var) {
        String str = this.b;
        if (str != null) {
            ow6Var.a = str;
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
        if (obj != null && so5.class == obj.getClass()) {
            return Arrays.equals(this.a, ((so5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return jm9.k(ksb.m("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}

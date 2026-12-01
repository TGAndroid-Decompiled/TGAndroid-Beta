package defpackage;

import java.util.Arrays;
public final class to5 implements ej7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public to5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override
    public final kq4 a() {
        return null;
    }

    @Override
    public final void b(pw6 pw6Var) {
        String str = this.b;
        if (str != null) {
            pw6Var.a = str;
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
        if (obj != null && to5.class == obj.getClass()) {
            return Arrays.equals(this.a, ((to5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return mm9.k(nsb.m("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}

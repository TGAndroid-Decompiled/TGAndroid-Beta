package defpackage;

import java.util.Arrays;
public final class vn5 implements di7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public vn5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override
    public final np4 a() {
        return null;
    }

    @Override
    public final void b(rv6 rv6Var) {
        String str = this.b;
        if (str != null) {
            rv6Var.a = str;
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
        if (obj != null && vn5.class == obj.getClass()) {
            return Arrays.equals(this.a, ((vn5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return jl9.k(irb.m("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}

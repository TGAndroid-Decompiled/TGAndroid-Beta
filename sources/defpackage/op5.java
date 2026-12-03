package defpackage;

import java.util.Arrays;
public final class op5 implements yj7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public op5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override
    public final er4 a() {
        return null;
    }

    @Override
    public final void b(jx6 jx6Var) {
        String str = this.b;
        if (str != null) {
            jx6Var.a = str;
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
        if (obj != null && op5.class == obj.getClass()) {
            return Arrays.equals(this.a, ((op5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return ep9.k(zzb.l("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}

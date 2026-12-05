package defpackage;

import java.util.Arrays;
public final class vp5 implements jk7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public vp5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override
    public final mr4 a() {
        return null;
    }

    @Override
    public final void b(tx6 tx6Var) {
        String str = this.b;
        if (str != null) {
            tx6Var.a = str;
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
        if (obj != null && vp5.class == obj.getClass()) {
            return Arrays.equals(this.a, ((vp5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return io9.k(wub.m("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}

package defpackage;

import java.util.Arrays;
public final class bp5 implements gj7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public bp5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override
    public final qq4 a() {
        return null;
    }

    @Override
    public final void b(cx6 cx6Var) {
        String str = this.b;
        if (str != null) {
            cx6Var.a = str;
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
        if (obj != null && bp5.class == obj.getClass()) {
            return Arrays.equals(this.a, ((bp5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return loa.l(loa.o("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}

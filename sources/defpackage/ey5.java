package defpackage;

import java.util.Arrays;
public final class ey5 implements ot7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public ey5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override
    public final ix4 a() {
        return null;
    }

    @Override
    public final void b(y67 y67Var) {
        String str = this.b;
        if (str != null) {
            y67Var.a = str;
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
        if (obj != null && ey5.class == obj.getClass()) {
            return Arrays.equals(this.a, ((ey5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return xyb.i(xyb.l("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}

package defpackage;

import j$.util.Objects;
import java.util.Arrays;
public final class i35 extends bx5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public i35(String str, byte[] bArr, String str2, String str3) {
        super("GEOB");
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && i35.class == obj.getClass()) {
                i35 i35Var = (i35) obj;
                if (Objects.equals(this.b, i35Var.b) && this.c.equals(i35Var.c) && this.d.equals(i35Var.d) && Arrays.equals(this.e, i35Var.e)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        String str = this.b;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return Arrays.hashCode(this.e) + xv2.k(xv2.k((527 + i) * 31, 31, this.c), 31, this.d);
    }

    @Override
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}

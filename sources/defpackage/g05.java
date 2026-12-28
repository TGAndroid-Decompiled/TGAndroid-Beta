package defpackage;

import j$.util.Objects;
import java.util.Arrays;
public final class g05 extends ks5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public g05(String str, byte[] bArr, String str2, String str3) {
        super("GEOB");
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && g05.class == obj.getClass()) {
                g05 g05Var = (g05) obj;
                if (Objects.equals(this.b, g05Var.b) && this.c.equals(g05Var.c) && this.d.equals(g05Var.d) && Arrays.equals(this.e, g05Var.e)) {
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
        return Arrays.hashCode(this.e) + du2.k(du2.k((527 + i) * 31, 31, this.c), 31, this.d);
    }

    @Override
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}

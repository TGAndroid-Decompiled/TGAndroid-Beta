package defpackage;

import j$.util.Objects;
import java.util.Arrays;
public final class h05 extends ms5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public h05(String str, byte[] bArr, String str2, String str3) {
        super("GEOB");
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && h05.class == obj.getClass()) {
                h05 h05Var = (h05) obj;
                if (Objects.equals(this.b, h05Var.b) && this.c.equals(h05Var.c) && this.d.equals(h05Var.d) && Arrays.equals(this.e, h05Var.e)) {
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
        return Arrays.hashCode(this.e) + eu2.k(eu2.k((527 + i) * 31, 31, this.c), 31, this.d);
    }

    @Override
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}

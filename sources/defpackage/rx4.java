package defpackage;

import j$.util.Objects;
import java.util.Arrays;
public final class rx4 extends fp5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public rx4(String str, byte[] bArr, String str2, String str3) {
        super("GEOB");
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && rx4.class == obj.getClass()) {
                rx4 rx4Var = (rx4) obj;
                if (Objects.equals(this.b, rx4Var.b) && this.c.equals(rx4Var.c) && this.d.equals(rx4Var.d) && Arrays.equals(this.e, rx4Var.e)) {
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
        return Arrays.hashCode(this.e) + os2.k(os2.k((527 + i) * 31, 31, this.c), 31, this.d);
    }

    @Override
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}

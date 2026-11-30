package defpackage;

import j$.util.Objects;
import java.util.Arrays;
public final class lv4 extends vm5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public lv4(String str, byte[] bArr, String str2, String str3) {
        super("GEOB");
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && lv4.class == obj.getClass()) {
                lv4 lv4Var = (lv4) obj;
                if (Objects.equals(this.b, lv4Var.b) && this.c.equals(lv4Var.c) && this.d.equals(lv4Var.d) && Arrays.equals(this.e, lv4Var.e)) {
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
        return Arrays.hashCode(this.e) + ks2.j(ks2.j((527 + i) * 31, 31, this.c), 31, this.d);
    }

    @Override
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}

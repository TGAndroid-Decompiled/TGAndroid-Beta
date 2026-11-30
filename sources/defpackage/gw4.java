package defpackage;

import j$.util.Objects;
import java.util.Arrays;
public final class gw4 extends zn5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public gw4(String str, byte[] bArr, String str2, String str3) {
        super("GEOB");
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && gw4.class == obj.getClass()) {
                gw4 gw4Var = (gw4) obj;
                if (Objects.equals(this.b, gw4Var.b) && this.c.equals(gw4Var.c) && this.d.equals(gw4Var.d) && Arrays.equals(this.e, gw4Var.e)) {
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
        return Arrays.hashCode(this.e) + ls2.j(ls2.j((527 + i) * 31, 31, this.c), 31, this.d);
    }

    @Override
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}

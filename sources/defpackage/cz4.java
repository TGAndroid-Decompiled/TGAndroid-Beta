package defpackage;

import j$.util.Objects;
import java.util.Arrays;
public final class cz4 extends es5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public cz4(String str, byte[] bArr, String str2, String str3) {
        super("GEOB");
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && cz4.class == obj.getClass()) {
                cz4 cz4Var = (cz4) obj;
                if (Objects.equals(this.b, cz4Var.b) && this.c.equals(cz4Var.c) && this.d.equals(cz4Var.d) && Arrays.equals(this.e, cz4Var.e)) {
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
        return Arrays.hashCode(this.e) + zu2.h(zu2.h((527 + i) * 31, 31, this.c), 31, this.d);
    }

    @Override
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}

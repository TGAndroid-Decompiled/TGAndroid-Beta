package defpackage;

import j$.util.Objects;
import java.util.Arrays;
public final class m45 extends iy5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public m45(String str, byte[] bArr, String str2, String str3) {
        super("GEOB");
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && m45.class == obj.getClass()) {
                m45 m45Var = (m45) obj;
                if (Objects.equals(this.b, m45Var.b) && this.c.equals(m45Var.c) && this.d.equals(m45Var.d) && Arrays.equals(this.e, m45Var.e)) {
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
        return Arrays.hashCode(this.e) + ax2.k(ax2.k((527 + i) * 31, 31, this.c), 31, this.d);
    }

    @Override
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}

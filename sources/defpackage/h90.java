package defpackage;

import java.util.Arrays;
public final class h90 extends a13 {
    public final String a;
    public final byte[] b;

    public h90(String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof a13) {
                a13 a13Var = (a13) obj;
                h90 h90Var = (h90) a13Var;
                if (this.a.equals(h90Var.a)) {
                    if (a13Var instanceof h90) {
                        h90Var = (h90) a13Var;
                    }
                    if (Arrays.equals(this.b, h90Var.b)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "File{filename=" + this.a + ", contents=" + Arrays.toString(this.b) + "}";
    }
}

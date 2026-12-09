package defpackage;

import java.util.Arrays;
public final class r90 extends k13 {
    public final String a;
    public final byte[] b;

    public r90(String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof k13) {
                k13 k13Var = (k13) obj;
                r90 r90Var = (r90) k13Var;
                if (this.a.equals(r90Var.a)) {
                    if (k13Var instanceof r90) {
                        r90Var = (r90) k13Var;
                    }
                    if (Arrays.equals(this.b, r90Var.b)) {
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

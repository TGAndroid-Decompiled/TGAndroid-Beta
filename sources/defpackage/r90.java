package defpackage;

import java.util.Arrays;
public final class r90 extends i13 {
    public final String a;
    public final byte[] b;

    public r90(String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof i13) {
                i13 i13Var = (i13) obj;
                r90 r90Var = (r90) i13Var;
                if (this.a.equals(r90Var.a)) {
                    if (i13Var instanceof r90) {
                        r90Var = (r90) i13Var;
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

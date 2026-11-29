package defpackage;

import java.util.Arrays;
public final class j90 extends j03 {
    public final String a;
    public final byte[] b;

    public j90(String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof j03) {
                j03 j03Var = (j03) obj;
                j90 j90Var = (j90) j03Var;
                if (this.a.equals(j90Var.a)) {
                    if (j03Var instanceof j90) {
                        j90Var = (j90) j03Var;
                    }
                    if (Arrays.equals(this.b, j90Var.b)) {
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

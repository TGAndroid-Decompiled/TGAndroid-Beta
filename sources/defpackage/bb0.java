package defpackage;

import java.util.Arrays;
public final class bb0 extends u33 {
    public final String a;
    public final byte[] b;

    public bb0(String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof u33) {
                u33 u33Var = (u33) obj;
                bb0 bb0Var = (bb0) u33Var;
                if (this.a.equals(bb0Var.a)) {
                    if (u33Var instanceof bb0) {
                        bb0Var = (bb0) u33Var;
                    }
                    if (Arrays.equals(this.b, bb0Var.b)) {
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

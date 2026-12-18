package defpackage;

import java.util.Arrays;
public final class da0 extends z23 {
    public final String a;
    public final byte[] b;

    public da0(String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof z23) {
                z23 z23Var = (z23) obj;
                da0 da0Var = (da0) z23Var;
                if (this.a.equals(da0Var.a)) {
                    if (z23Var instanceof da0) {
                        da0Var = (da0) z23Var;
                    }
                    if (Arrays.equals(this.b, da0Var.b)) {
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

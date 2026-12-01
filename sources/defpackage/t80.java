package defpackage;

import java.util.Arrays;
public final class t80 extends h03 {
    public final String a;
    public final byte[] b;

    public t80(String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof h03) {
                h03 h03Var = (h03) obj;
                t80 t80Var = (t80) h03Var;
                if (this.a.equals(t80Var.a)) {
                    if (h03Var instanceof t80) {
                        t80Var = (t80) h03Var;
                    }
                    if (Arrays.equals(this.b, t80Var.b)) {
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

package defpackage;

import java.util.Arrays;
public final class m90 extends f13 {
    public final String a;
    public final byte[] b;

    public m90(String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof f13) {
                f13 f13Var = (f13) obj;
                m90 m90Var = (m90) f13Var;
                if (this.a.equals(m90Var.a)) {
                    if (f13Var instanceof m90) {
                        m90Var = (m90) f13Var;
                    }
                    if (Arrays.equals(this.b, m90Var.b)) {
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

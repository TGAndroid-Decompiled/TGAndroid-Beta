package defpackage;

import java.util.Arrays;
public final class ga0 extends lz2 {
    public final String a;
    public final byte[] b;

    public ga0(String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof lz2) {
                lz2 lz2Var = (lz2) obj;
                ga0 ga0Var = (ga0) lz2Var;
                if (this.a.equals(ga0Var.a)) {
                    if (lz2Var instanceof ga0) {
                        ga0Var = (ga0) lz2Var;
                    }
                    if (Arrays.equals(this.b, ga0Var.b)) {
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

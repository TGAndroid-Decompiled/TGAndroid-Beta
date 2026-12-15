package defpackage;

import java.util.Arrays;
public final class s90 extends u13 {
    public final String a;
    public final byte[] b;

    public s90(String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof u13) {
                u13 u13Var = (u13) obj;
                s90 s90Var = (s90) u13Var;
                if (this.a.equals(s90Var.a)) {
                    if (u13Var instanceof s90) {
                        s90Var = (s90) u13Var;
                    }
                    if (Arrays.equals(this.b, s90Var.b)) {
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

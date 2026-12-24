package defpackage;

import java.util.Arrays;
public final class db0 extends c43 {
    public final String a;
    public final byte[] b;

    public db0(String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof c43) {
                c43 c43Var = (c43) obj;
                db0 db0Var = (db0) c43Var;
                if (this.a.equals(db0Var.a)) {
                    if (c43Var instanceof db0) {
                        db0Var = (db0) c43Var;
                    }
                    if (Arrays.equals(this.b, db0Var.b)) {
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

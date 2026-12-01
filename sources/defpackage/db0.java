package defpackage;

import android.util.Base64;
import java.util.Arrays;
public final class db0 {
    public final String a;
    public final byte[] b;
    public final gr8 c;

    public db0(String str, byte[] bArr, gr8 gr8Var) {
        this.a = str;
        this.b = bArr;
        this.c = gr8Var;
    }

    public static v07 a() {
        v07 v07Var = new v07((byte) 8);
        v07Var.d = gr8.a;
        return v07Var;
    }

    public final db0 b(gr8 gr8Var) {
        v07 a = a();
        a.o0(this.a);
        if (gr8Var != null) {
            a.d = gr8Var;
            a.c = this.b;
            return a.v();
        }
        s5d.j("Null priority");
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof db0) {
            db0 db0Var = (db0) obj;
            if (this.a.equals(db0Var.a) && Arrays.equals(this.b, db0Var.b) && this.c.equals(db0Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        String encodeToString;
        byte[] bArr = this.b;
        if (bArr == null) {
            encodeToString = "";
        } else {
            encodeToString = Base64.encodeToString(bArr, 2);
        }
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return m00.k(sb, encodeToString, ")");
    }
}

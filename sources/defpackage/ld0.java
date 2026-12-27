package defpackage;

import android.util.Base64;
import java.util.Arrays;
public final class ld0 {
    public final String a;
    public final byte[] b;
    public final q39 c;

    public ld0(String str, byte[] bArr, q39 q39Var) {
        this.a = str;
        this.b = bArr;
        this.c = q39Var;
    }

    public static ta7 a() {
        ta7 ta7Var = new ta7((byte) 8);
        ta7Var.d = q39.a;
        return ta7Var;
    }

    public final ld0 b(q39 q39Var) {
        ta7 a = a();
        a.p0(this.a);
        if (q39Var != null) {
            a.d = q39Var;
            a.c = this.b;
            return a.q();
        }
        yaf.i("Null priority");
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ld0) {
            ld0 ld0Var = (ld0) obj;
            if (this.a.equals(ld0Var.a) && Arrays.equals(this.b, ld0Var.b) && this.c.equals(ld0Var.c)) {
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
        return w50.k(sb, encodeToString, ")");
    }
}

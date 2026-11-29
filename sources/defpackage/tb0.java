package defpackage;

import android.util.Base64;
import java.util.Arrays;
public final class tb0 {
    public final String a;
    public final byte[] b;
    public final dp8 c;

    public tb0(String str, byte[] bArr, dp8 dp8Var) {
        this.a = str;
        this.b = bArr;
        this.c = dp8Var;
    }

    public static oz6 a() {
        oz6 oz6Var = new oz6((byte) 8);
        oz6Var.d = dp8.a;
        return oz6Var;
    }

    public final tb0 b(dp8 dp8Var) {
        oz6 a = a();
        a.k0(this.a);
        if (dp8Var != null) {
            a.d = dp8Var;
            a.c = this.b;
            return a.u();
        }
        w3d.j("Null priority");
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof tb0) {
            tb0 tb0Var = (tb0) obj;
            if (this.a.equals(tb0Var.a) && Arrays.equals(this.b, tb0Var.b) && this.c.equals(tb0Var.c)) {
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
        return b10.k(sb, encodeToString, ")");
    }
}

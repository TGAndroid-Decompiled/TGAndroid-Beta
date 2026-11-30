package defpackage;

import android.util.Base64;
import java.util.Arrays;
public final class ta0 {
    public final String a;
    public final byte[] b;
    public final cq8 c;

    public ta0(String str, byte[] bArr, cq8 cq8Var) {
        this.a = str;
        this.b = bArr;
        this.c = cq8Var;
    }

    public static wz6 a() {
        wz6 wz6Var = new wz6((byte) 8);
        wz6Var.d = cq8.a;
        return wz6Var;
    }

    public final ta0 b(cq8 cq8Var) {
        wz6 a = a();
        a.k0(this.a);
        if (cq8Var != null) {
            a.d = cq8Var;
            a.c = this.b;
            return a.u();
        }
        p4d.j("Null priority");
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ta0) {
            ta0 ta0Var = (ta0) obj;
            if (this.a.equals(ta0Var.a) && Arrays.equals(this.b, ta0Var.b) && this.c.equals(ta0Var.c)) {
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
        return b00.k(sb, encodeToString, ")");
    }
}

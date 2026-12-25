package defpackage;

import android.util.Base64;
import java.util.Arrays;
public final class nd0 {
    public final String a;
    public final byte[] b;
    public final v29 c;

    public nd0(String str, byte[] bArr, v29 v29Var) {
        this.a = str;
        this.b = bArr;
        this.c = v29Var;
    }

    public static ma7 a() {
        ma7 ma7Var = new ma7((byte) 8);
        ma7Var.d = v29.a;
        return ma7Var;
    }

    public final nd0 b(v29 v29Var) {
        ma7 a = a();
        a.r0(this.a);
        if (v29Var != null) {
            a.d = v29Var;
            a.c = this.b;
            return a.o();
        }
        pod.j("Null priority");
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nd0) {
            nd0 nd0Var = (nd0) obj;
            if (this.a.equals(nd0Var.a) && Arrays.equals(this.b, nd0Var.b) && this.c.equals(nd0Var.c)) {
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
        return y50.k(sb, encodeToString, ")");
    }
}

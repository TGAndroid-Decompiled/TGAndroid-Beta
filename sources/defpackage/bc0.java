package defpackage;

import android.util.Base64;
import java.util.Arrays;
public final class bc0 {
    public final String a;
    public final byte[] b;
    public final su8 c;

    public bc0(String str, byte[] bArr, su8 su8Var) {
        this.a = str;
        this.b = bArr;
        this.c = su8Var;
    }

    public static j37 a() {
        j37 j37Var = new j37((byte) 8);
        j37Var.d = su8.a;
        return j37Var;
    }

    public final bc0 b(su8 su8Var) {
        j37 a = a();
        a.p0(this.a);
        if (su8Var != null) {
            a.d = su8Var;
            a.c = this.b;
            return a.q();
        }
        c9d.i("Null priority");
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bc0) {
            bc0 bc0Var = (bc0) obj;
            if (this.a.equals(bc0Var.a) && Arrays.equals(this.b, bc0Var.b) && this.c.equals(bc0Var.c)) {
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
        return k10.k(sb, encodeToString, ")");
    }
}

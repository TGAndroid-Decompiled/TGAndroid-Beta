package defpackage;

import android.util.Base64;
import java.util.Arrays;
public final class cc0 {
    public final String a;
    public final byte[] b;
    public final fx8 c;

    public cc0(String str, byte[] bArr, fx8 fx8Var) {
        this.a = str;
        this.b = bArr;
        this.c = fx8Var;
    }

    public static b57 a() {
        b57 b57Var = new b57((byte) 8);
        b57Var.d = fx8.a;
        return b57Var;
    }

    public final cc0 b(fx8 fx8Var) {
        b57 a = a();
        a.o0(this.a);
        if (fx8Var != null) {
            a.d = fx8Var;
            a.c = this.b;
            return a.l();
        }
        hed.e("Null priority");
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cc0) {
            cc0 cc0Var = (cc0) obj;
            if (this.a.equals(cc0Var.a) && Arrays.equals(this.b, cc0Var.b) && this.c.equals(cc0Var.c)) {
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
        return o40.l(sb, encodeToString, ")");
    }
}

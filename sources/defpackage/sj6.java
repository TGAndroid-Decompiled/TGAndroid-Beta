package defpackage;

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;
public final class sj6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new rj6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        tj6 tj6Var = (tj6) hashMap.get("content-transfer-encoding");
        String str2 = null;
        if (tj6Var == null) {
            str = null;
        } else {
            str = tj6Var.a;
        }
        if ("base64".equals(str)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        tj6 tj6Var2 = (tj6) hashMap.get("content-transfer-encoding");
        if (tj6Var2 != null) {
            str2 = tj6Var2.a;
        }
        if ("quoted-printable".equalsIgnoreCase(str2)) {
            return new uj6(bufferedInputStream, (byte) 0);
        }
        return bufferedInputStream;
    }
}

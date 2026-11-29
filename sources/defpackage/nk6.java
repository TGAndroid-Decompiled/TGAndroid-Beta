package defpackage;

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;
public final class nk6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new mk6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        ok6 ok6Var = (ok6) hashMap.get("content-transfer-encoding");
        String str2 = null;
        if (ok6Var == null) {
            str = null;
        } else {
            str = ok6Var.a;
        }
        if ("base64".equals(str)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        ok6 ok6Var2 = (ok6) hashMap.get("content-transfer-encoding");
        if (ok6Var2 != null) {
            str2 = ok6Var2.a;
        }
        if ("quoted-printable".equalsIgnoreCase(str2)) {
            return new pk6(bufferedInputStream, (byte) 0);
        }
        return bufferedInputStream;
    }
}

package defpackage;

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;
public final class gq6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new fq6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        hq6 hq6Var = (hq6) hashMap.get("content-transfer-encoding");
        String str2 = null;
        if (hq6Var == null) {
            str = null;
        } else {
            str = hq6Var.a;
        }
        if ("base64".equals(str)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        hq6 hq6Var2 = (hq6) hashMap.get("content-transfer-encoding");
        if (hq6Var2 != null) {
            str2 = hq6Var2.a;
        }
        if ("quoted-printable".equalsIgnoreCase(str2)) {
            return new iq6(bufferedInputStream, (byte) 0);
        }
        return bufferedInputStream;
    }
}

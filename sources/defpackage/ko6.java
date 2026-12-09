package defpackage;

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;
public final class ko6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new jo6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        lo6 lo6Var = (lo6) hashMap.get("content-transfer-encoding");
        String str2 = null;
        if (lo6Var == null) {
            str = null;
        } else {
            str = lo6Var.a;
        }
        if ("base64".equals(str)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        lo6 lo6Var2 = (lo6) hashMap.get("content-transfer-encoding");
        if (lo6Var2 != null) {
            str2 = lo6Var2.a;
        }
        if ("quoted-printable".equalsIgnoreCase(str2)) {
            return new mo6(bufferedInputStream, (byte) 0);
        }
        return bufferedInputStream;
    }
}

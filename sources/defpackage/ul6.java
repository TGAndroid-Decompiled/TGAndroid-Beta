package defpackage;

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;
public final class ul6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new tl6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        vl6 vl6Var = (vl6) hashMap.get("content-transfer-encoding");
        String str2 = null;
        if (vl6Var == null) {
            str = null;
        } else {
            str = vl6Var.a;
        }
        if ("base64".equals(str)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        vl6 vl6Var2 = (vl6) hashMap.get("content-transfer-encoding");
        if (vl6Var2 != null) {
            str2 = vl6Var2.a;
        }
        if ("quoted-printable".equalsIgnoreCase(str2)) {
            return new wl6(bufferedInputStream, (byte) 0);
        }
        return bufferedInputStream;
    }
}

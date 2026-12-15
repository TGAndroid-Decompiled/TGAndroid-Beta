package defpackage;

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;
public final class kp6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new jp6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        lp6 lp6Var = (lp6) hashMap.get("content-transfer-encoding");
        String str2 = null;
        if (lp6Var == null) {
            str = null;
        } else {
            str = lp6Var.a;
        }
        if ("base64".equals(str)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        lp6 lp6Var2 = (lp6) hashMap.get("content-transfer-encoding");
        if (lp6Var2 != null) {
            str2 = lp6Var2.a;
        }
        if ("quoted-printable".equalsIgnoreCase(str2)) {
            return new mp6(bufferedInputStream, (byte) 0);
        }
        return bufferedInputStream;
    }
}

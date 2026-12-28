package defpackage;

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;
public final class lp6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new kp6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        mp6 mp6Var = (mp6) hashMap.get("content-transfer-encoding");
        String str2 = null;
        if (mp6Var == null) {
            str = null;
        } else {
            str = mp6Var.a;
        }
        if ("base64".equals(str)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        mp6 mp6Var2 = (mp6) hashMap.get("content-transfer-encoding");
        if (mp6Var2 != null) {
            str2 = mp6Var2.a;
        }
        if ("quoted-printable".equalsIgnoreCase(str2)) {
            return new np6(bufferedInputStream, (byte) 0);
        }
        return bufferedInputStream;
    }
}

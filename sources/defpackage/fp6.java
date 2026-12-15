package defpackage;

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;
public final class fp6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new ep6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        gp6 gp6Var = (gp6) hashMap.get("content-transfer-encoding");
        String str2 = null;
        if (gp6Var == null) {
            str = null;
        } else {
            str = gp6Var.a;
        }
        if ("base64".equals(str)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        gp6 gp6Var2 = (gp6) hashMap.get("content-transfer-encoding");
        if (gp6Var2 != null) {
            str2 = gp6Var2.a;
        }
        if ("quoted-printable".equalsIgnoreCase(str2)) {
            return new hp6(bufferedInputStream, (byte) 0);
        }
        return bufferedInputStream;
    }
}

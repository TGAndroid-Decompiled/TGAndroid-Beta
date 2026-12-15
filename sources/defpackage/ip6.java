package defpackage;

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;
public final class ip6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new hp6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        jp6 jp6Var = (jp6) hashMap.get("content-transfer-encoding");
        String str2 = null;
        if (jp6Var == null) {
            str = null;
        } else {
            str = jp6Var.a;
        }
        if ("base64".equals(str)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        jp6 jp6Var2 = (jp6) hashMap.get("content-transfer-encoding");
        if (jp6Var2 != null) {
            str2 = jp6Var2.a;
        }
        if ("quoted-printable".equalsIgnoreCase(str2)) {
            return new kp6(bufferedInputStream, (byte) 0);
        }
        return bufferedInputStream;
    }
}

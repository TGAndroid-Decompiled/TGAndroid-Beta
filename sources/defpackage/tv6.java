package defpackage;

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;
public final class tv6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new sv6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        uv6 uv6Var = (uv6) hashMap.get("content-transfer-encoding");
        String str2 = null;
        if (uv6Var == null) {
            str = null;
        } else {
            str = uv6Var.a;
        }
        if ("base64".equals(str)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        uv6 uv6Var2 = (uv6) hashMap.get("content-transfer-encoding");
        if (uv6Var2 != null) {
            str2 = uv6Var2.a;
        }
        if ("quoted-printable".equalsIgnoreCase(str2)) {
            return new vv6(bufferedInputStream, (byte) 0);
        }
        return bufferedInputStream;
    }
}

package defpackage;

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;
public final class aw6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new zv6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        bw6 bw6Var = (bw6) hashMap.get("content-transfer-encoding");
        String str2 = null;
        if (bw6Var == null) {
            str = null;
        } else {
            str = bw6Var.a;
        }
        if ("base64".equals(str)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        bw6 bw6Var2 = (bw6) hashMap.get("content-transfer-encoding");
        if (bw6Var2 != null) {
            str2 = bw6Var2.a;
        }
        if ("quoted-printable".equalsIgnoreCase(str2)) {
            return new cw6(bufferedInputStream, (byte) 0);
        }
        return bufferedInputStream;
    }
}

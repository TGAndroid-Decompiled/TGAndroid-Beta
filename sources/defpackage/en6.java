package defpackage;

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;
public final class en6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new dn6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        fn6 fn6Var = (fn6) hashMap.get("content-transfer-encoding");
        String str2 = null;
        if (fn6Var == null) {
            str = null;
        } else {
            str = fn6Var.a;
        }
        if ("base64".equals(str)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        fn6 fn6Var2 = (fn6) hashMap.get("content-transfer-encoding");
        if (fn6Var2 != null) {
            str2 = fn6Var2.a;
        }
        if ("quoted-printable".equalsIgnoreCase(str2)) {
            return new gn6(bufferedInputStream, (byte) 0);
        }
        return bufferedInputStream;
    }
}

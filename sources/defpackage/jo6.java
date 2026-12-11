package defpackage;

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;
public final class jo6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new io6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        ko6 ko6Var = (ko6) hashMap.get("content-transfer-encoding");
        String str2 = null;
        if (ko6Var == null) {
            str = null;
        } else {
            str = ko6Var.a;
        }
        if ("base64".equals(str)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        ko6 ko6Var2 = (ko6) hashMap.get("content-transfer-encoding");
        if (ko6Var2 != null) {
            str2 = ko6Var2.a;
        }
        if ("quoted-printable".equalsIgnoreCase(str2)) {
            return new lo6(bufferedInputStream, (byte) 0);
        }
        return bufferedInputStream;
    }
}

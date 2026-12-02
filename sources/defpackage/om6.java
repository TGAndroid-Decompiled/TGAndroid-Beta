package defpackage;

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;
public final class om6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new nm6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        pm6 pm6Var = (pm6) hashMap.get("content-transfer-encoding");
        String str2 = null;
        if (pm6Var == null) {
            str = null;
        } else {
            str = pm6Var.a;
        }
        if ("base64".equals(str)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        pm6 pm6Var2 = (pm6) hashMap.get("content-transfer-encoding");
        if (pm6Var2 != null) {
            str2 = pm6Var2.a;
        }
        if ("quoted-printable".equalsIgnoreCase(str2)) {
            return new qm6(bufferedInputStream, (byte) 0);
        }
        return bufferedInputStream;
    }
}

package defpackage;

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;
public final class qu6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new pu6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        ru6 ru6Var = (ru6) hashMap.get("content-transfer-encoding");
        String str2 = null;
        if (ru6Var == null) {
            str = null;
        } else {
            str = ru6Var.a;
        }
        if ("base64".equals(str)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        ru6 ru6Var2 = (ru6) hashMap.get("content-transfer-encoding");
        if (ru6Var2 != null) {
            str2 = ru6Var2.a;
        }
        if ("quoted-printable".equalsIgnoreCase(str2)) {
            return new su6(bufferedInputStream, (byte) 0);
        }
        return bufferedInputStream;
    }
}

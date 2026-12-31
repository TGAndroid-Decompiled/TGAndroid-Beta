package defpackage;

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;
public final class pm6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new om6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        qm6 qm6Var = (qm6) hashMap.get("content-transfer-encoding");
        String str2 = null;
        if (qm6Var == null) {
            str = null;
        } else {
            str = qm6Var.a;
        }
        if ("base64".equals(str)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        qm6 qm6Var2 = (qm6) hashMap.get("content-transfer-encoding");
        if (qm6Var2 != null) {
            str2 = qm6Var2.a;
        }
        if ("quoted-printable".equalsIgnoreCase(str2)) {
            return new rm6(bufferedInputStream, (byte) 0);
        }
        return bufferedInputStream;
    }
}

package defpackage;

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;
public final class nm6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new mm6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        om6 om6Var = (om6) hashMap.get("content-transfer-encoding");
        String str2 = null;
        if (om6Var == null) {
            str = null;
        } else {
            str = om6Var.a;
        }
        if ("base64".equals(str)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        om6 om6Var2 = (om6) hashMap.get("content-transfer-encoding");
        if (om6Var2 != null) {
            str2 = om6Var2.a;
        }
        if ("quoted-printable".equalsIgnoreCase(str2)) {
            return new pm6(bufferedInputStream, (byte) 0);
        }
        return bufferedInputStream;
    }
}

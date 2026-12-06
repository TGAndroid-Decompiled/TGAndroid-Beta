package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public abstract class ppe {
    public static r93 a(wi9 wi9Var, String str, p99 p99Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = yaf.d(str, p99Var.c);
        long j = p99Var.a;
        long j2 = p99Var.b;
        String a = wi9Var.a();
        if (a == null) {
            a = yaf.d(((ai0) wi9Var.b.get(0)).a, p99Var.c).toString();
        }
        String str2 = a;
        u4f.l(d, "The uri must be set.");
        return new r93(d, 1, null, ng9.h, j, j2, str2, i);
    }
}

package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public abstract class mse {
    public static ia3 a(wk9 wk9Var, String str, qb9 qb9Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = qdf.d(str, qb9Var.c);
        long j = qb9Var.a;
        long j2 = qb9Var.b;
        String a = wk9Var.a();
        if (a == null) {
            a = qdf.d(((gi0) wk9Var.b.get(0)).a, qb9Var.c).toString();
        }
        String str2 = a;
        m7f.l(d, "The uri must be set.");
        return new ia3(d, 1, null, oi9.h, j, j2, str2, i);
    }
}

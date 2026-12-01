package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public abstract class sme {
    public static t83 a(mg9 mg9Var, String str, a79 a79Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = w7f.d(str, a79Var.c);
        long j = a79Var.a;
        long j2 = a79Var.b;
        String a = mg9Var.a();
        if (a == null) {
            a = w7f.d(((hh0) mg9Var.b.get(0)).a, a79Var.c).toString();
        }
        String str2 = a;
        u1f.l(d, "The uri must be set.");
        return new t83(d, 1, null, ee9.h, j, j2, str2, i);
    }
}

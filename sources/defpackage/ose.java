package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public abstract class ose {
    public static ia3 a(yk9 yk9Var, String str, sb9 sb9Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = sdf.d(str, sb9Var.c);
        long j = sb9Var.a;
        long j2 = sb9Var.b;
        String a = yk9Var.a();
        if (a == null) {
            a = sdf.d(((gi0) yk9Var.b.get(0)).a, sb9Var.c).toString();
        }
        String str2 = a;
        o7f.l(d, "The uri must be set.");
        return new ia3(d, 1, null, qi9.h, j, j2, str2, i);
    }
}

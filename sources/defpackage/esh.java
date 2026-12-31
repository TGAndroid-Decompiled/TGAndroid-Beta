package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public abstract class esh {
    public static z73 a(ig9 ig9Var, String str, n79 n79Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = eei.d(str, n79Var.c);
        long j = n79Var.a;
        long j2 = n79Var.b;
        String b = ig9Var.b();
        if (b == null) {
            b = eei.d(((qi0) ig9Var.b.get(0)).a, n79Var.c).toString();
        }
        String str2 = b;
        a7i.l(d, "The uri must be set.");
        return new z73(d, 1, null, be9.h, j, j2, str2, i);
    }
}

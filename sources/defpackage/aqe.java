package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public abstract class aqe {
    public static u93 a(rj9 rj9Var, String str, la9 la9Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = lbf.d(str, la9Var.c);
        long j = la9Var.a;
        long j2 = la9Var.b;
        String a = rj9Var.a();
        if (a == null) {
            a = lbf.d(((gi0) rj9Var.b.get(0)).a, la9Var.c).toString();
        }
        String str2 = a;
        g5f.l(d, "The uri must be set.");
        return new u93(d, 1, null, ih9.h, j, j2, str2, i);
    }
}

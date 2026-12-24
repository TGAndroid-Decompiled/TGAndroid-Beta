package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public abstract class a6f {
    public static sc3 a(nt9 nt9Var, String str, ik9 ik9Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = brf.d(str, ik9Var.c);
        long j = ik9Var.a;
        long j2 = ik9Var.b;
        String a = nt9Var.a();
        if (a == null) {
            a = brf.d(((sj0) nt9Var.b.get(0)).a, ik9Var.c).toString();
        }
        String str2 = a;
        alf.l(d, "The uri must be set.");
        return new sc3(d, 1, null, er9.h, j, j2, str2, i);
    }
}

package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public abstract class fgh {
    public static n93 a(bk9 bk9Var, String str, cb9 cb9Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = m1i.d(str, cb9Var.c);
        long j = cb9Var.a;
        long j2 = cb9Var.b;
        String a = bk9Var.a();
        if (a == null) {
            a = m1i.d(((wi0) bk9Var.b.get(0)).a, cb9Var.c).toString();
        }
        String str2 = a;
        evh.l(d, "The uri must be set.");
        return new n93(d, 1, null, th9.h, j, j2, str2, i);
    }
}

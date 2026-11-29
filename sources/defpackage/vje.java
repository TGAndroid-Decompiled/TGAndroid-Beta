package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public abstract class vje {
    public static v83 a(oe9 oe9Var, String str, c59 c59Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = n5f.d(str, c59Var.c);
        long j = c59Var.a;
        long j2 = c59Var.b;
        String a = oe9Var.a();
        if (a == null) {
            a = n5f.d(((xh0) oe9Var.b.get(0)).a, c59Var.c).toString();
        }
        String str2 = a;
        kze.l(d, "The uri must be set.");
        return new v83(d, 1, null, gc9.h, j, j2, str2, i);
    }
}

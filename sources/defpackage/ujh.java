package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public abstract class ujh {
    public static o93 a(tl9 tl9Var, String str, vc9 vc9Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = b5i.d(str, vc9Var.c);
        long j = vc9Var.a;
        long j2 = vc9Var.b;
        String a = tl9Var.a();
        if (a == null) {
            a = b5i.d(((wi0) tl9Var.b.get(0)).a, vc9Var.c).toString();
        }
        String str2 = a;
        wyh.l(d, "The uri must be set.");
        return new o93(d, 1, null, lj9.h, j, j2, str2, i);
    }
}

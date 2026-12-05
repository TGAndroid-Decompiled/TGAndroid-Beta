package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public abstract class kpe {
    public static m93 a(li9 li9Var, String str, g99 g99Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = saf.d(str, g99Var.c);
        long j = g99Var.a;
        long j2 = g99Var.b;
        String a = li9Var.a();
        if (a == null) {
            a = saf.d(((vh0) li9Var.b.get(0)).a, g99Var.c).toString();
        }
        String str2 = a;
        q4f.l(d, "The uri must be set.");
        return new m93(d, 1, null, dg9.h, j, j2, str2, i);
    }
}

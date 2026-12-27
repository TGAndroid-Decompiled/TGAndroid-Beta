package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public abstract class hpg {
    public static kc3 a(gt9 gt9Var, String str, dk9 dk9Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = oah.d(str, dk9Var.c);
        long j = dk9Var.a;
        long j2 = dk9Var.b;
        String a = gt9Var.a();
        if (a == null) {
            a = oah.d(((pj0) gt9Var.b.get(0)).a, dk9Var.c).toString();
        }
        String str2 = a;
        i4h.l(d, "The uri must be set.");
        return new kc3(d, 1, null, yq9.h, j, j2, str2, i);
    }
}

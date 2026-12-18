package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public abstract class n3f {
    public static ob3 a(vr9 vr9Var, String str, oi9 oi9Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = oof.d(str, oi9Var.c);
        long j = oi9Var.a;
        long j2 = oi9Var.b;
        String a = vr9Var.a();
        if (a == null) {
            a = oof.d(((si0) vr9Var.b.get(0)).a, oi9Var.c).toString();
        }
        String str2 = a;
        nif.l(d, "The uri must be set.");
        return new ob3(d, 1, null, mp9.h, j, j2, str2, i);
    }
}

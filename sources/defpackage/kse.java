package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public abstract class kse {
    public static ia3 a(vk9 vk9Var, String str, pb9 pb9Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = odf.d(str, pb9Var.c);
        long j = pb9Var.a;
        long j2 = pb9Var.b;
        String a = vk9Var.a();
        if (a == null) {
            a = odf.d(((gi0) vk9Var.b.get(0)).a, pb9Var.c).toString();
        }
        String str2 = a;
        k7f.l(d, "The uri must be set.");
        return new ia3(d, 1, null, ni9.h, j, j2, str2, i);
    }
}

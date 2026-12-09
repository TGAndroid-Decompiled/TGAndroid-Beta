package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public abstract class iqe {
    public static w93 a(ak9 ak9Var, String str, ua9 ua9Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = tbf.d(str, ua9Var.c);
        long j = ua9Var.a;
        long j2 = ua9Var.b;
        String a = ak9Var.a();
        if (a == null) {
            a = tbf.d(((fi0) ak9Var.b.get(0)).a, ua9Var.c).toString();
        }
        String str2 = a;
        p5f.l(d, "The uri must be set.");
        return new w93(d, 1, null, rh9.h, j, j2, str2, i);
    }
}

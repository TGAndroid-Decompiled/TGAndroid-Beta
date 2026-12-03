package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public abstract class une {
    public static n93 a(fh9 fh9Var, String str, x79 x79Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = z8f.d(str, x79Var.c);
        long j = x79Var.a;
        long j2 = x79Var.b;
        String a = fh9Var.a();
        if (a == null) {
            a = z8f.d(((vh0) fh9Var.b.get(0)).a, x79Var.c).toString();
        }
        String str2 = a;
        v2f.l(d, "The uri must be set.");
        return new n93(d, 1, null, ye9.h, j, j2, str2, i);
    }
}

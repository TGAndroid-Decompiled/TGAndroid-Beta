package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public abstract class vne {
    public static m93 a(fh9 fh9Var, String str, x79 x79Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = a9f.d(str, x79Var.c);
        long j = x79Var.a;
        long j2 = x79Var.b;
        String a = fh9Var.a();
        if (a == null) {
            a = a9f.d(((uh0) fh9Var.b.get(0)).a, x79Var.c).toString();
        }
        String str2 = a;
        w2f.l(d, "The uri must be set.");
        return new m93(d, 1, null, ye9.h, j, j2, str2, i);
    }
}

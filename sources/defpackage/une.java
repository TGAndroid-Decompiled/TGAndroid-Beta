package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public abstract class une {
    public static m93 a(eh9 eh9Var, String str, w79 w79Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = z8f.d(str, w79Var.c);
        long j = w79Var.a;
        long j2 = w79Var.b;
        String a = eh9Var.a();
        if (a == null) {
            a = z8f.d(((uh0) eh9Var.b.get(0)).a, w79Var.c).toString();
        }
        String str2 = a;
        v2f.l(d, "The uri must be set.");
        return new m93(d, 1, null, xe9.h, j, j2, str2, i);
    }
}

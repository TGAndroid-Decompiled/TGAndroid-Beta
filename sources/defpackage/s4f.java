package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public abstract class s4f {
    public static qc3 a(ns9 ns9Var, String str, ij9 ij9Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = tpf.d(str, ij9Var.c);
        long j = ij9Var.a;
        long j2 = ij9Var.b;
        String a = ns9Var.a();
        if (a == null) {
            a = tpf.d(((sj0) ns9Var.b.get(0)).a, ij9Var.c).toString();
        }
        String str2 = a;
        tjf.l(d, "The uri must be set.");
        return new qc3(d, 1, null, eq9.h, j, j2, str2, i);
    }
}

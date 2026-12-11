package defpackage;

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
public abstract class rj9 {
    public final sr4 a;
    public final bu5 b;
    public final long c;
    public final List d;
    public final la9 e;

    public rj9(sr4 sr4Var, bu5 bu5Var, e7a e7aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        g5f.f(!bu5Var.isEmpty());
        this.a = sr4Var;
        this.b = bu5.q(bu5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = e7aVar.b(this);
        long j = e7aVar.c;
        long j2 = e7aVar.b;
        String str = nkc.a;
        this.c = nkc.b0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract q83 b();

    public la9 c() {
        return null;
    }
}

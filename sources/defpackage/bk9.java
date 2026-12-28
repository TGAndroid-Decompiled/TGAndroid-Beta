package defpackage;

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
public abstract class bk9 {
    public final dt4 a;
    public final dv5 b;
    public final long c;
    public final List d;
    public final cb9 e;

    public bk9(dt4 dt4Var, dv5 dv5Var, v7a v7aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        evh.f(!dv5Var.isEmpty());
        this.a = dt4Var;
        this.b = dv5.q(dv5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = v7aVar.b(this);
        long j = v7aVar.c;
        long j2 = v7aVar.b;
        String str = t7f.a;
        this.c = t7f.g0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract j83 c();

    public cb9 d() {
        return null;
    }
}

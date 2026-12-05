package defpackage;

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
public abstract class li9 {
    public final mr4 a;
    public final rs5 b;
    public final long c;
    public final List d;
    public final g99 e;

    public li9(mr4 mr4Var, rs5 rs5Var, g6a g6aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        q4f.f(!rs5Var.isEmpty());
        this.a = mr4Var;
        this.b = rs5.q(rs5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = g6aVar.b(this);
        long j = g6aVar.c;
        long j2 = g6aVar.b;
        String str = wjc.a;
        this.c = wjc.b0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract i83 b();

    public g99 c() {
        return null;
    }
}

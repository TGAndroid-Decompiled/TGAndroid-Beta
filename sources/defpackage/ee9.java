package defpackage;

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
public abstract class ee9 {
    public final ip4 a;
    public final op5 b;
    public final long c;
    public final List d;
    public final v49 e;

    public ee9(ip4 ip4Var, op5 op5Var, y1a y1aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        yye.f(!op5Var.isEmpty());
        this.a = ip4Var;
        this.b = op5.q(op5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = y1aVar.b(this);
        long j = y1aVar.c;
        long j2 = y1aVar.b;
        String str = xec.a;
        this.c = xec.b0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract s63 b();

    public v49 c() {
        return null;
    }
}

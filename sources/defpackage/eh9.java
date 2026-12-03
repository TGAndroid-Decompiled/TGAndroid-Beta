package defpackage;

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
public abstract class eh9 {
    public final cr4 a;
    public final is5 b;
    public final long c;
    public final List d;
    public final w79 e;

    public eh9(cr4 cr4Var, is5 is5Var, x4a x4aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        v2f.f(!is5Var.isEmpty());
        this.a = cr4Var;
        this.b = is5.q(is5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = x4aVar.b(this);
        long j = x4aVar.c;
        long j2 = x4aVar.b;
        String str = gic.a;
        this.c = gic.b0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract i83 b();

    public w79 c() {
        return null;
    }
}

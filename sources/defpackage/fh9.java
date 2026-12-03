package defpackage;

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
public abstract class fh9 {
    public final er4 a;
    public final ks5 b;
    public final long c;
    public final List d;
    public final x79 e;

    public fh9(er4 er4Var, ks5 ks5Var, y4a y4aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        v2f.f(!ks5Var.isEmpty());
        this.a = er4Var;
        this.b = ks5.q(ks5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = y4aVar.b(this);
        long j = y4aVar.c;
        long j2 = y4aVar.b;
        String str = hic.a;
        this.c = hic.b0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract j83 b();

    public x79 c() {
        return null;
    }
}

package defpackage;

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
public abstract class tl9 {
    public final et4 a;
    public final fv5 b;
    public final long c;
    public final List d;
    public final vc9 e;

    public tl9(et4 et4Var, fv5 fv5Var, q9a q9aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        wyh.f(!fv5Var.isEmpty());
        this.a = et4Var;
        this.b = fv5.q(fv5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = q9aVar.b(this);
        long j = q9aVar.c;
        long j2 = q9aVar.b;
        String str = lbf.a;
        this.c = lbf.g0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract k83 c();

    public vc9 d() {
        return null;
    }
}

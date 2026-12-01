package defpackage;

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
public abstract class mg9 {
    public final jq4 a;
    public final or5 b;
    public final long c;
    public final List d;
    public final a79 e;

    public mg9(jq4 jq4Var, or5 or5Var, e4a e4aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        u1f.f(!or5Var.isEmpty());
        this.a = jq4Var;
        this.b = or5.q(or5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = e4aVar.b(this);
        long j = e4aVar.c;
        long j2 = e4aVar.b;
        String str = ghc.a;
        this.c = ghc.b0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract p73 b();

    public a79 c() {
        return null;
    }
}

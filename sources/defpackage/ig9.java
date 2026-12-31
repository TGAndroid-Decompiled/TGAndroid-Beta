package defpackage;

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
public abstract class ig9 {
    public final qq4 a;
    public final vr5 b;
    public final long c;
    public final List d;
    public final n79 e;

    public ig9(qq4 qq4Var, vr5 vr5Var, p3a p3aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        a7i.f(!vr5Var.isEmpty());
        this.a = qq4Var;
        this.b = vr5.q(vr5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = p3aVar.b(this);
        long j = p3aVar.c;
        long j2 = p3aVar.b;
        String str = pjf.a;
        this.c = pjf.g0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String b() {
        return null;
    }

    public abstract v63 c();

    public n79 d() {
        return null;
    }
}

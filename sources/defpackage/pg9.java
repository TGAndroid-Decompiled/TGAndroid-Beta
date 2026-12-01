package defpackage;

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
public abstract class pg9 {
    public final jq4 a;
    public final or5 b;
    public final long c;
    public final List d;
    public final f79 e;

    public pg9(jq4 jq4Var, or5 or5Var, i4a i4aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        y1f.f(!or5Var.isEmpty());
        this.a = jq4Var;
        this.b = or5.q(or5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = i4aVar.b(this);
        long j = i4aVar.c;
        long j2 = i4aVar.b;
        String str = mhc.a;
        this.c = mhc.b0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract p73 b();

    public f79 c() {
        return null;
    }
}

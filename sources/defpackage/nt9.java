package defpackage;

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
public abstract class nt9 {
    public final ix4 a;
    public final b16 b;
    public final long c;
    public final List d;
    public final ik9 e;

    public nt9(ix4 ix4Var, b16 b16Var, xha xhaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        alf.f(!b16Var.isEmpty());
        this.a = ix4Var;
        this.b = b16.q(b16Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = xhaVar.b(this);
        long j = xhaVar.c;
        long j2 = xhaVar.b;
        String str = ayc.a;
        this.c = ayc.g0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract ob3 b();

    public ik9 c() {
        return null;
    }
}

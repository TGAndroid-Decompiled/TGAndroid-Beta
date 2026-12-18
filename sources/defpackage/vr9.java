package defpackage;

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
public abstract class vr9 {
    public final ew4 a;
    public final uz5 b;
    public final long c;
    public final List d;
    public final oi9 e;

    public vr9(ew4 ew4Var, uz5 uz5Var, hga hgaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        nif.f(!uz5Var.isEmpty());
        this.a = ew4Var;
        this.b = uz5.q(uz5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = hgaVar.b(this);
        long j = hgaVar.c;
        long j2 = hgaVar.b;
        String str = ovc.a;
        this.c = ovc.g0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract ka3 b();

    public oi9 c() {
        return null;
    }
}

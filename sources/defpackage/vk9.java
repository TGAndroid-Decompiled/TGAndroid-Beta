package defpackage;

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
public abstract class vk9 {
    public final hs4 a;
    public final yu5 b;
    public final long c;
    public final List d;
    public final pb9 e;

    public vk9(hs4 hs4Var, yu5 yu5Var, l8a l8aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        k7f.f(!yu5Var.isEmpty());
        this.a = hs4Var;
        this.b = yu5.q(yu5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = l8aVar.b(this);
        long j = l8aVar.c;
        long j2 = l8aVar.b;
        String str = nmc.a;
        this.c = nmc.b0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract e93 b();

    public pb9 d() {
        return null;
    }
}

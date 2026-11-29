package defpackage;

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
public abstract class oe9 {
    public final np4 a;
    public final kq5 b;
    public final long c;
    public final List d;
    public final c59 e;

    public oe9(np4 np4Var, kq5 kq5Var, g2a g2aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        kze.f(!kq5Var.isEmpty());
        this.a = np4Var;
        this.b = kq5.q(kq5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = g2aVar.b(this);
        long j = g2aVar.c;
        long j2 = g2aVar.b;
        String str = ifc.a;
        this.c = ifc.b0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract r73 b();

    public c59 c() {
        return null;
    }
}

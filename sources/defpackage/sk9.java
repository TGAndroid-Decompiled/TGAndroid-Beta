package defpackage;

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
public abstract class sk9 {
    public final fs4 a;
    public final wu5 b;
    public final long c;
    public final List d;
    public final mb9 e;

    public sk9(fs4 fs4Var, wu5 wu5Var, i8a i8aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        a7f.f(!wu5Var.isEmpty());
        this.a = fs4Var;
        this.b = wu5.q(wu5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = i8aVar.b(this);
        long j = i8aVar.c;
        long j2 = i8aVar.b;
        String str = gmc.a;
        this.c = gmc.b0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract e93 b();

    public mb9 d() {
        return null;
    }
}

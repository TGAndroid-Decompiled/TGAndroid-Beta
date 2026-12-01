package defpackage;

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
public abstract class pg9 {
    public final kq4 a;
    public final pr5 b;
    public final long c;
    public final List d;
    public final d79 e;

    public pg9(kq4 kq4Var, pr5 pr5Var, h4a h4aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        x1f.f(!pr5Var.isEmpty());
        this.a = kq4Var;
        this.b = pr5.q(pr5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = h4aVar.b(this);
        long j = h4aVar.c;
        long j2 = h4aVar.b;
        String str = jhc.a;
        this.c = jhc.b0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract p73 b();

    public d79 c() {
        return null;
    }
}

package defpackage;

import android.net.Uri;
import java.util.ArrayList;
public final class vi9 extends wi9 {
    public final p99 f;
    public final cp8 h;

    public vi9(or4 or4Var, ys5 ys5Var, p6a p6aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(or4Var, ys5Var, p6aVar, arrayList, arrayList2, arrayList3);
        p99 p99Var;
        Uri.parse(((ai0) ys5Var.get(0)).a);
        long j = p6aVar.e;
        if (j <= 0) {
            p99Var = null;
        } else {
            p99Var = new p99(p6aVar.d, j, null);
        }
        this.f = p99Var;
        this.h = p99Var == null ? new cp8(new p99(0L, -1L, null), (byte) 17) : null;
    }

    @Override
    public final String a() {
        return null;
    }

    @Override
    public final n83 b() {
        return this.h;
    }

    @Override
    public final p99 c() {
        return this.f;
    }
}

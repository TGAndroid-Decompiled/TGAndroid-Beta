package defpackage;

import android.net.Uri;
import java.util.ArrayList;
public final class og9 extends pg9 {
    public final d79 f;
    public final ic9 h;

    public og9(kq4 kq4Var, pr5 pr5Var, g4a g4aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(kq4Var, pr5Var, g4aVar, arrayList, arrayList2, arrayList3);
        d79 d79Var;
        Uri.parse(((hh0) pr5Var.get(0)).a);
        long j = g4aVar.e;
        if (j <= 0) {
            d79Var = null;
        } else {
            d79Var = new d79(g4aVar.d, j, null);
        }
        this.f = d79Var;
        this.h = d79Var == null ? new ic9(new d79(0L, -1L, null), (byte) 12) : null;
    }

    @Override
    public final String a() {
        return null;
    }

    @Override
    public final p73 b() {
        return this.h;
    }

    @Override
    public final d79 c() {
        return this.f;
    }
}

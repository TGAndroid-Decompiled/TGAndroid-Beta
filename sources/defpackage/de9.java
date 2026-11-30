package defpackage;

import android.net.Uri;
import java.util.ArrayList;
public final class de9 extends ee9 {
    public final v49 f;
    public final gh9 h;

    public de9(ip4 ip4Var, op5 op5Var, x1a x1aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(ip4Var, op5Var, x1aVar, arrayList, arrayList2, arrayList3);
        v49 v49Var;
        Uri.parse(((xg0) op5Var.get(0)).a);
        long j = x1aVar.e;
        if (j <= 0) {
            v49Var = null;
        } else {
            v49Var = new v49(x1aVar.d, j, null);
        }
        this.f = v49Var;
        this.h = v49Var == null ? new gh9(new v49(0L, -1L, null), (byte) 10) : null;
    }

    @Override
    public final String a() {
        return null;
    }

    @Override
    public final s63 b() {
        return this.h;
    }

    @Override
    public final v49 c() {
        return this.f;
    }
}

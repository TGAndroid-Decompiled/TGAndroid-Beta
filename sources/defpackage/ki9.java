package defpackage;

import android.net.Uri;
import java.util.ArrayList;
public final class ki9 extends li9 {
    public final g99 f;
    public final vp8 h;

    public ki9(mr4 mr4Var, rs5 rs5Var, f6a f6aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(mr4Var, rs5Var, f6aVar, arrayList, arrayList2, arrayList3);
        g99 g99Var;
        Uri.parse(((vh0) rs5Var.get(0)).a);
        long j = f6aVar.e;
        if (j <= 0) {
            g99Var = null;
        } else {
            g99Var = new g99(f6aVar.d, j, null);
        }
        this.f = g99Var;
        this.h = g99Var == null ? new vp8(new g99(0L, -1L, null), (byte) 18) : null;
    }

    @Override
    public final String a() {
        return null;
    }

    @Override
    public final i83 b() {
        return this.h;
    }

    @Override
    public final g99 c() {
        return this.f;
    }
}

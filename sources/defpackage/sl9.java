package defpackage;

import android.net.Uri;
import java.util.ArrayList;
public final class sl9 extends tl9 {
    public final vc9 f;
    public final hj8 h;

    public sl9(et4 et4Var, fv5 fv5Var, p9a p9aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(et4Var, fv5Var, p9aVar, arrayList, arrayList2, arrayList3);
        vc9 vc9Var;
        Uri.parse(((wi0) fv5Var.get(0)).a);
        long j = p9aVar.e;
        if (j <= 0) {
            vc9Var = null;
        } else {
            vc9Var = new vc9(p9aVar.d, j, null);
        }
        this.f = vc9Var;
        this.h = vc9Var == null ? new hj8(new vc9(0L, -1L, null), (byte) 19) : null;
    }

    @Override
    public final String a() {
        return null;
    }

    @Override
    public final k83 c() {
        return this.h;
    }

    @Override
    public final vc9 d() {
        return this.f;
    }
}

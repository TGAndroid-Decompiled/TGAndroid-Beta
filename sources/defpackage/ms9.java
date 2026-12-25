package defpackage;

import android.net.Uri;
import java.util.ArrayList;
public final class ms9 extends ns9 {
    public final ij9 f;
    public final dv8 h;

    public ms9(gx4 gx4Var, x06 x06Var, wga wgaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(gx4Var, x06Var, wgaVar, arrayList, arrayList2, arrayList3);
        ij9 ij9Var;
        Uri.parse(((sj0) x06Var.get(0)).a);
        long j = wgaVar.e;
        if (j <= 0) {
            ij9Var = null;
        } else {
            ij9Var = new ij9(wgaVar.d, j, null);
        }
        this.f = ij9Var;
        this.h = ij9Var == null ? new dv8(new ij9(0L, -1L, null), (byte) 19) : null;
    }

    @Override
    public final String a() {
        return null;
    }

    @Override
    public final mb3 b() {
        return this.h;
    }

    @Override
    public final ij9 c() {
        return this.f;
    }
}

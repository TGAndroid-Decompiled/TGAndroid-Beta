package defpackage;

import android.net.Uri;
import java.util.ArrayList;
public final class hg9 extends ig9 {
    public final n79 f;
    public final g88 h;

    public hg9(qq4 qq4Var, vr5 vr5Var, o3a o3aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(qq4Var, vr5Var, o3aVar, arrayList, arrayList2, arrayList3);
        n79 n79Var;
        Uri.parse(((qi0) vr5Var.get(0)).a);
        long j = o3aVar.e;
        if (j <= 0) {
            n79Var = null;
        } else {
            n79Var = new n79(o3aVar.d, j, null);
        }
        this.f = n79Var;
        this.h = n79Var == null ? new g88(new n79(0L, -1L, null), (byte) 27) : null;
    }

    @Override
    public final String b() {
        return null;
    }

    @Override
    public final v63 c() {
        return this.h;
    }

    @Override
    public final n79 d() {
        return this.f;
    }
}

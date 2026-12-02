package defpackage;

import android.net.Uri;
import java.util.ArrayList;
public final class eh9 extends fh9 {
    public final x79 f;
    public final yt8 h;

    public eh9(dr4 dr4Var, js5 js5Var, x4a x4aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(dr4Var, js5Var, x4aVar, arrayList, arrayList2, arrayList3);
        x79 x79Var;
        Uri.parse(((uh0) js5Var.get(0)).a);
        long j = x4aVar.e;
        if (j <= 0) {
            x79Var = null;
        } else {
            x79Var = new x79(x4aVar.d, j, null);
        }
        this.f = x79Var;
        this.h = x79Var == null ? new yt8(new x79(0L, -1L, null), (byte) 17) : null;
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
    public final x79 c() {
        return this.f;
    }
}

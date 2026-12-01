package defpackage;

import android.net.Uri;
import java.util.ArrayList;
public final class lg9 extends mg9 {
    public final a79 f;
    public final fc9 h;

    public lg9(jq4 jq4Var, or5 or5Var, d4a d4aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(jq4Var, or5Var, d4aVar, arrayList, arrayList2, arrayList3);
        a79 a79Var;
        Uri.parse(((hh0) or5Var.get(0)).a);
        long j = d4aVar.e;
        if (j <= 0) {
            a79Var = null;
        } else {
            a79Var = new a79(d4aVar.d, j, null);
        }
        this.f = a79Var;
        this.h = a79Var == null ? new fc9(new a79(0L, -1L, null), (byte) 12) : null;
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
    public final a79 c() {
        return this.f;
    }
}

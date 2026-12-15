package defpackage;

import android.net.Uri;
import java.util.ArrayList;
public final class rk9 extends sk9 {
    public final mb9 f;
    public final fv8 h;

    public rk9(fs4 fs4Var, wu5 wu5Var, h8a h8aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(fs4Var, wu5Var, h8aVar, arrayList, arrayList2, arrayList3);
        mb9 mb9Var;
        Uri.parse(((gi0) wu5Var.get(0)).a);
        long j = h8aVar.e;
        if (j <= 0) {
            mb9Var = null;
        } else {
            mb9Var = new mb9(h8aVar.d, j, null);
        }
        this.f = mb9Var;
        this.h = mb9Var == null ? new fv8(new mb9(0L, -1L, null), (byte) 16) : null;
    }

    @Override
    public final String a() {
        return null;
    }

    @Override
    public final e93 b() {
        return this.h;
    }

    @Override
    public final mb9 d() {
        return this.f;
    }
}

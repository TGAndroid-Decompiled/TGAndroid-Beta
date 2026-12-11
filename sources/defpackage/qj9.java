package defpackage;

import android.net.Uri;
import java.util.ArrayList;
public final class qj9 extends rj9 {
    public final la9 f;
    public final q79 h;

    public qj9(sr4 sr4Var, bu5 bu5Var, d7a d7aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(sr4Var, bu5Var, d7aVar, arrayList, arrayList2, arrayList3);
        la9 la9Var;
        Uri.parse(((gi0) bu5Var.get(0)).a);
        long j = d7aVar.e;
        if (j <= 0) {
            la9Var = null;
        } else {
            la9Var = new la9(d7aVar.d, j, null);
        }
        this.f = la9Var;
        this.h = la9Var == null ? new q79(new la9(0L, -1L, null), (byte) 14) : null;
    }

    @Override
    public final String a() {
        return null;
    }

    @Override
    public final q83 b() {
        return this.h;
    }

    @Override
    public final la9 c() {
        return this.f;
    }
}

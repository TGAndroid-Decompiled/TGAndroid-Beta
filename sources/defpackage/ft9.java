package defpackage;

import android.net.Uri;
import java.util.ArrayList;
public final class ft9 extends gt9 {
    public final dk9 f;
    public final c89 h;

    public ft9(cx4 cx4Var, t06 t06Var, oha ohaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(cx4Var, t06Var, ohaVar, arrayList, arrayList2, arrayList3);
        dk9 dk9Var;
        Uri.parse(((pj0) t06Var.get(0)).a);
        long j = ohaVar.e;
        if (j <= 0) {
            dk9Var = null;
        } else {
            dk9Var = new dk9(ohaVar.d, j, null);
        }
        this.f = dk9Var;
        this.h = dk9Var == null ? new c89(new dk9(0L, -1L, null), (byte) 16) : null;
    }

    @Override
    public final String a() {
        return null;
    }

    @Override
    public final gb3 b() {
        return this.h;
    }

    @Override
    public final dk9 c() {
        return this.f;
    }
}

package defpackage;

import android.net.Uri;
import java.util.ArrayList;
public final class ur9 extends vr9 {
    public final oi9 f;
    public final it8 h;

    public ur9(ew4 ew4Var, uz5 uz5Var, gga ggaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(ew4Var, uz5Var, ggaVar, arrayList, arrayList2, arrayList3);
        oi9 oi9Var;
        Uri.parse(((si0) uz5Var.get(0)).a);
        long j = ggaVar.e;
        if (j <= 0) {
            oi9Var = null;
        } else {
            oi9Var = new oi9(ggaVar.d, j, null);
        }
        this.f = oi9Var;
        this.h = oi9Var == null ? new it8(new oi9(0L, -1L, null), (byte) 18) : null;
    }

    @Override
    public final String a() {
        return null;
    }

    @Override
    public final ka3 b() {
        return this.h;
    }

    @Override
    public final oi9 c() {
        return this.f;
    }
}

package defpackage;

import android.net.Uri;
import java.util.ArrayList;
public final class mt9 extends nt9 {
    public final ik9 f;
    public final dw8 h;

    public mt9(ix4 ix4Var, b16 b16Var, wha whaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(ix4Var, b16Var, whaVar, arrayList, arrayList2, arrayList3);
        ik9 ik9Var;
        Uri.parse(((sj0) b16Var.get(0)).a);
        long j = whaVar.e;
        if (j <= 0) {
            ik9Var = null;
        } else {
            ik9Var = new ik9(whaVar.d, j, null);
        }
        this.f = ik9Var;
        this.h = ik9Var == null ? new dw8(new ik9(0L, -1L, null), (byte) 19) : null;
    }

    @Override
    public final String a() {
        return null;
    }

    @Override
    public final ob3 b() {
        return this.h;
    }

    @Override
    public final ik9 c() {
        return this.f;
    }
}

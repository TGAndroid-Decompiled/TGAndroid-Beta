package defpackage;

import android.net.Uri;
import java.util.ArrayList;
public final class kf9 extends lf9 {
    public final b69 f;
    public final es8 h;

    public kf9(np4 np4Var, sq5 sq5Var, e3a e3aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(np4Var, sq5Var, e3aVar, arrayList, arrayList2, arrayList3);
        b69 b69Var;
        Uri.parse(((xg0) sq5Var.get(0)).a);
        long j = e3aVar.e;
        if (j <= 0) {
            b69Var = null;
        } else {
            b69Var = new b69(e3aVar.d, j, null);
        }
        this.f = b69Var;
        this.h = b69Var == null ? new es8(new b69(0L, -1L, null), (byte) 17) : null;
    }

    @Override
    public final String a() {
        return null;
    }

    @Override
    public final v63 b() {
        return this.h;
    }

    @Override
    public final b69 c() {
        return this.f;
    }
}

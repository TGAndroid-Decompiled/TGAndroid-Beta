package defpackage;

import android.net.Uri;
import java.util.ArrayList;
public final class ne9 extends oe9 {
    public final c59 f;
    public final dr8 h;

    public ne9(np4 np4Var, kq5 kq5Var, f2a f2aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(np4Var, kq5Var, f2aVar, arrayList, arrayList2, arrayList3);
        c59 c59Var;
        Uri.parse(((xh0) kq5Var.get(0)).a);
        long j = f2aVar.e;
        if (j <= 0) {
            c59Var = null;
        } else {
            c59Var = new c59(f2aVar.d, j, null);
        }
        this.f = c59Var;
        this.h = c59Var == null ? new dr8(new c59(0L, -1L, null), (byte) 17) : null;
    }

    @Override
    public final String a() {
        return null;
    }

    @Override
    public final r73 b() {
        return this.h;
    }

    @Override
    public final c59 c() {
        return this.f;
    }
}

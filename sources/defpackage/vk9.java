package defpackage;

import android.net.Uri;
import java.util.ArrayList;
public final class vk9 extends wk9 {
    public final qb9 f;
    public final jv8 h;

    public vk9(is4 is4Var, zu5 zu5Var, l8a l8aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(is4Var, zu5Var, l8aVar, arrayList, arrayList2, arrayList3);
        qb9 qb9Var;
        Uri.parse(((gi0) zu5Var.get(0)).a);
        long j = l8aVar.e;
        if (j <= 0) {
            qb9Var = null;
        } else {
            qb9Var = new qb9(l8aVar.d, j, null);
        }
        this.f = qb9Var;
        this.h = qb9Var == null ? new jv8(new qb9(0L, -1L, null), (byte) 16) : null;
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
    public final qb9 d() {
        return this.f;
    }
}

package defpackage;

import android.net.Uri;
import java.util.ArrayList;
public final class sm9 extends tm9 {
    public final od9 f;
    public final hm8 h;

    public sm9(is4 is4Var, lv5 lv5Var, iaa iaaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(is4Var, lv5Var, iaaVar, arrayList, arrayList2, arrayList3);
        od9 od9Var;
        Uri.parse(((gi0) lv5Var.get(0)).a);
        long j = iaaVar.e;
        if (j <= 0) {
            od9Var = null;
        } else {
            od9Var = new od9(iaaVar.d, j, null);
        }
        this.f = od9Var;
        this.h = od9Var == null ? new hm8(new od9(0L, -1L, null), (byte) 19) : null;
    }

    @Override
    public final String b() {
        return null;
    }

    @Override
    public final z83 c() {
        return this.h;
    }

    @Override
    public final od9 d() {
        return this.f;
    }
}

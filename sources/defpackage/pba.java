package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
public final class pba implements zmc {
    public final byte a;
    public final sba b;

    public pba(sba sbaVar, byte b) {
        this.a = b;
        this.b = sbaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        sba sbaVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = sbaVar.X1;
                hd7 hd7Var = sbaVar.m2;
                sbaVar.e2 = str;
                byte b2 = sbaVar.i2;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            sbaVar.c1(false, true);
                            sbaVar.Z0(true);
                            return;
                        }
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        bm.r(hd7Var);
                        arrayList.clear();
                        arrayList.addAll(xo0.f(sbaVar.h2.id));
                        sbaVar.c1(false, true);
                        sbaVar.Z0(true);
                        return;
                    } else {
                        bm.r(hd7Var);
                        bm.g3(hd7Var, 350L);
                        return;
                    }
                }
                bm.r(hd7Var);
                bm.g3(hd7Var, 350L);
                return;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = sbaVar.X1;
                if (!TextUtils.isEmpty(sbaVar.e2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    sbaVar.d1(true, true);
                    sbaVar.Z0(true);
                    return;
                }
                return;
        }
    }
}

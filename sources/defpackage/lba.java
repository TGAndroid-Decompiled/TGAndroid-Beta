package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
public final class lba implements qmc {
    public final byte a;
    public final oba b;

    public lba(oba obaVar, byte b) {
        this.a = b;
        this.b = obaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        oba obaVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = obaVar.X1;
                dd7 dd7Var = obaVar.m2;
                obaVar.e2 = str;
                byte b2 = obaVar.i2;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            obaVar.c1(false, true);
                            obaVar.Z0(true);
                            return;
                        }
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        bm.r(dd7Var);
                        arrayList.clear();
                        arrayList.addAll(xo0.f(obaVar.h2.id));
                        obaVar.c1(false, true);
                        obaVar.Z0(true);
                        return;
                    } else {
                        bm.r(dd7Var);
                        bm.g3(dd7Var, 350L);
                        return;
                    }
                }
                bm.r(dd7Var);
                bm.g3(dd7Var, 350L);
                return;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = obaVar.X1;
                if (!TextUtils.isEmpty(obaVar.e2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    obaVar.d1(true, true);
                    obaVar.Z0(true);
                    return;
                }
                return;
        }
    }
}

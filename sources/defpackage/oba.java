package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
public final class oba implements xmc {
    public final byte a;
    public final rba b;

    public oba(rba rbaVar, byte b) {
        this.a = b;
        this.b = rbaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        rba rbaVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = rbaVar.X1;
                gd7 gd7Var = rbaVar.m2;
                rbaVar.e2 = str;
                byte b2 = rbaVar.i2;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            rbaVar.c1(false, true);
                            rbaVar.Z0(true);
                            return;
                        }
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        bm.r(gd7Var);
                        arrayList.clear();
                        arrayList.addAll(xo0.f(rbaVar.h2.id));
                        rbaVar.c1(false, true);
                        rbaVar.Z0(true);
                        return;
                    } else {
                        bm.r(gd7Var);
                        bm.g3(gd7Var, 350L);
                        return;
                    }
                }
                bm.r(gd7Var);
                bm.g3(gd7Var, 350L);
                return;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = rbaVar.X1;
                if (!TextUtils.isEmpty(rbaVar.e2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    rbaVar.d1(true, true);
                    rbaVar.Z0(true);
                    return;
                }
                return;
        }
    }
}

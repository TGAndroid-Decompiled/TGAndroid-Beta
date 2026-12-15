package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
public final class rba implements cnc {
    public final byte a;
    public final uba b;

    public rba(uba ubaVar, byte b) {
        this.a = b;
        this.b = ubaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        uba ubaVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = ubaVar.X1;
                jd7 jd7Var = ubaVar.m2;
                ubaVar.e2 = str;
                byte b2 = ubaVar.i2;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            ubaVar.c1(false, true);
                            ubaVar.Z0(true);
                            return;
                        }
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        bm.r(jd7Var);
                        arrayList.clear();
                        arrayList.addAll(xo0.f(ubaVar.h2.id));
                        ubaVar.c1(false, true);
                        ubaVar.Z0(true);
                        return;
                    } else {
                        bm.r(jd7Var);
                        bm.g3(jd7Var, 350L);
                        return;
                    }
                }
                bm.r(jd7Var);
                bm.g3(jd7Var, 350L);
                return;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = ubaVar.X1;
                if (!TextUtils.isEmpty(ubaVar.e2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    ubaVar.d1(true, true);
                    ubaVar.Z0(true);
                    return;
                }
                return;
        }
    }
}

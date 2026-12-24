package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
public final class dla implements kyc {
    public final byte a;
    public final gla b;

    public dla(gla glaVar, byte b) {
        this.a = b;
        this.b = glaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        gla glaVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = glaVar.a2;
                kk7 kk7Var = glaVar.p2;
                glaVar.h2 = str;
                byte b2 = glaVar.l2;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            glaVar.d1(false, true);
                            glaVar.a1(true);
                            return;
                        }
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        cn.r(kk7Var);
                        arrayList.clear();
                        arrayList.addAll(nq0.f(glaVar.k2.id));
                        glaVar.d1(false, true);
                        glaVar.a1(true);
                        return;
                    } else {
                        cn.r(kk7Var);
                        cn.h3(kk7Var, 350L);
                        return;
                    }
                }
                cn.r(kk7Var);
                cn.h3(kk7Var, 350L);
                return;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = glaVar.a2;
                if (!TextUtils.isEmpty(glaVar.h2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    glaVar.e1(true, true);
                    glaVar.a1(true);
                    return;
                }
                return;
        }
    }
}

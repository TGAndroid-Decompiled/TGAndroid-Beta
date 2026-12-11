package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
public final class gaa implements xkc {
    public final byte a;
    public final jaa b;

    public gaa(jaa jaaVar, byte b) {
        this.a = b;
        this.b = jaaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = jaaVar.X1;
                ic7 ic7Var = jaaVar.m2;
                jaaVar.e2 = str;
                byte b2 = jaaVar.i2;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            jaaVar.c1(false, true);
                            jaaVar.Z0(true);
                            return;
                        }
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        am.r(ic7Var);
                        arrayList.clear();
                        arrayList.addAll(xo0.f(jaaVar.h2.id));
                        jaaVar.c1(false, true);
                        jaaVar.Z0(true);
                        return;
                    } else {
                        am.r(ic7Var);
                        am.g3(ic7Var, 350L);
                        return;
                    }
                }
                am.r(ic7Var);
                am.g3(ic7Var, 350L);
                return;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = jaaVar.X1;
                if (!TextUtils.isEmpty(jaaVar.e2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    jaaVar.d1(true, true);
                    jaaVar.Z0(true);
                    return;
                }
                return;
        }
    }
}

package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
public final class bka implements cxc {
    public final byte a;
    public final fka b;

    public bka(fka fkaVar, byte b) {
        this.a = b;
        this.b = fkaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        fka fkaVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = fkaVar.a2;
                vj7 vj7Var = fkaVar.p2;
                fkaVar.h2 = str;
                byte b2 = fkaVar.l2;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            fkaVar.d1(false, true);
                            fkaVar.a1(true);
                            return;
                        }
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        cn.r(vj7Var);
                        arrayList.clear();
                        arrayList.addAll(mq0.f(fkaVar.k2.id));
                        fkaVar.d1(false, true);
                        fkaVar.a1(true);
                        return;
                    } else {
                        cn.r(vj7Var);
                        cn.h3(vj7Var, 350L);
                        return;
                    }
                }
                cn.r(vj7Var);
                cn.h3(vj7Var, 350L);
                return;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = fkaVar.a2;
                if (!TextUtils.isEmpty(fkaVar.h2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    fkaVar.e1(true, true);
                    fkaVar.a1(true);
                    return;
                }
                return;
        }
    }
}

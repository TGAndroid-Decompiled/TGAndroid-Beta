package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
public final class i5a implements rfc {
    public final byte a;
    public final l5a b;

    public i5a(l5a l5aVar, byte b) {
        this.a = b;
        this.b = l5aVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        l5a l5aVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = l5aVar.b2;
                pk7 pk7Var = l5aVar.q2;
                l5aVar.i2 = str;
                byte b2 = l5aVar.m2;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            l5aVar.i1(false, true);
                            l5aVar.f1(true);
                            return;
                        }
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        hm.r(pk7Var);
                        arrayList.clear();
                        arrayList.addAll(oo0.f(l5aVar.l2.id));
                        l5aVar.i1(false, true);
                        l5aVar.f1(true);
                        return;
                    } else {
                        hm.r(pk7Var);
                        hm.d3(pk7Var, 350L);
                        return;
                    }
                }
                hm.r(pk7Var);
                hm.d3(pk7Var, 350L);
                return;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = l5aVar.b2;
                if (!TextUtils.isEmpty(l5aVar.i2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    l5aVar.j1(true, true);
                    l5aVar.f1(true);
                    return;
                }
                return;
        }
    }
}

package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
public final class i6a implements ngc {
    public final byte a;
    public final l6a b;

    public i6a(l6a l6aVar, byte b) {
        this.a = b;
        this.b = l6aVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        l6a l6aVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = l6aVar.b2;
                wk7 wk7Var = l6aVar.q2;
                l6aVar.i2 = str;
                byte b2 = l6aVar.m2;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            l6aVar.i1(false, true);
                            l6aVar.f1(true);
                            return;
                        }
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        hl.r(wk7Var);
                        arrayList.clear();
                        arrayList.addAll(on0.f(l6aVar.l2.id));
                        l6aVar.i1(false, true);
                        l6aVar.f1(true);
                        return;
                    } else {
                        hl.r(wk7Var);
                        hl.e3(wk7Var, 350L);
                        return;
                    }
                }
                hl.r(wk7Var);
                hl.e3(wk7Var, 350L);
                return;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = l6aVar.b2;
                if (!TextUtils.isEmpty(l6aVar.i2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    l6aVar.j1(true, true);
                    l6aVar.f1(true);
                    return;
                }
                return;
        }
    }
}

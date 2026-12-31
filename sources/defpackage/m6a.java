package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
public final class m6a implements yjf {
    public final byte a;
    public final q6a b;

    public m6a(q6a q6aVar, byte b) {
        this.a = b;
        this.b = q6aVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        q6a q6aVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = q6aVar.a2;
                o6a o6aVar = q6aVar.p2;
                q6aVar.h2 = str;
                byte b2 = q6aVar.l2;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            q6aVar.d1(false, true);
                            q6aVar.a1(true);
                            return;
                        }
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        pm.r(o6aVar);
                        arrayList.clear();
                        arrayList.addAll(fp0.f(q6aVar.k2.id));
                        q6aVar.d1(false, true);
                        q6aVar.a1(true);
                        return;
                    } else {
                        pm.r(o6aVar);
                        pm.i3(o6aVar, 350L);
                        return;
                    }
                }
                pm.r(o6aVar);
                pm.i3(o6aVar, 350L);
                return;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = q6aVar.a2;
                if (!TextUtils.isEmpty(q6aVar.h2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    q6aVar.e1(true, true);
                    q6aVar.a1(true);
                    return;
                }
                return;
        }
    }
}

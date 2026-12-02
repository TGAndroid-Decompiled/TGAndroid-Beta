package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
public final class b8a implements qic {
    public final byte a;
    public final e8a b;

    public b8a(e8a e8aVar, byte b) {
        this.a = b;
        this.b = e8aVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        e8a e8aVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = e8aVar.X1;
                z87 z87Var = e8aVar.m2;
                e8aVar.e2 = str;
                byte b2 = e8aVar.i2;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            e8aVar.c1(false, true);
                            e8aVar.Z0(true);
                            return;
                        }
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        ol.r(z87Var);
                        arrayList.clear();
                        arrayList.addAll(lo0.f(e8aVar.h2.id));
                        e8aVar.c1(false, true);
                        e8aVar.Z0(true);
                        return;
                    } else {
                        ol.r(z87Var);
                        ol.e3(z87Var, 350L);
                        return;
                    }
                }
                ol.r(z87Var);
                ol.e3(z87Var, 350L);
                return;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = e8aVar.X1;
                if (!TextUtils.isEmpty(e8aVar.e2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    e8aVar.d1(true, true);
                    e8aVar.Z0(true);
                    return;
                }
                return;
        }
    }
}

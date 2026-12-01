package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
public final class l7a implements shc {
    public final byte a;
    public final o7a b;

    public l7a(o7a o7aVar, byte b) {
        this.a = b;
        this.b = o7aVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        o7a o7aVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = o7aVar.X1;
                g87 g87Var = o7aVar.m2;
                o7aVar.e2 = str;
                byte b2 = o7aVar.i2;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            o7aVar.c1(false, true);
                            o7aVar.Z0(true);
                            return;
                        }
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        gl.r(g87Var);
                        arrayList.clear();
                        arrayList.addAll(zn0.f(o7aVar.h2.id));
                        o7aVar.c1(false, true);
                        o7aVar.Z0(true);
                        return;
                    } else {
                        gl.r(g87Var);
                        gl.e3(g87Var, 350L);
                        return;
                    }
                }
                gl.r(g87Var);
                gl.e3(g87Var, 350L);
                return;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = o7aVar.X1;
                if (!TextUtils.isEmpty(o7aVar.e2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    o7aVar.d1(true, true);
                    o7aVar.Z0(true);
                    return;
                }
                return;
        }
    }
}

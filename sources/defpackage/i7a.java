package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
public final class i7a implements phc {
    public final byte a;
    public final l7a b;

    public i7a(l7a l7aVar, byte b) {
        this.a = b;
        this.b = l7aVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        l7a l7aVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = l7aVar.X1;
                f87 f87Var = l7aVar.m2;
                l7aVar.e2 = str;
                byte b2 = l7aVar.i2;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            l7aVar.c1(false, true);
                            l7aVar.Z0(true);
                            return;
                        }
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        gl.r(f87Var);
                        arrayList.clear();
                        arrayList.addAll(zn0.f(l7aVar.h2.id));
                        l7aVar.c1(false, true);
                        l7aVar.Z0(true);
                        return;
                    } else {
                        gl.r(f87Var);
                        gl.e3(f87Var, 350L);
                        return;
                    }
                }
                gl.r(f87Var);
                gl.e3(f87Var, 350L);
                return;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = l7aVar.X1;
                if (!TextUtils.isEmpty(l7aVar.e2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    l7aVar.d1(true, true);
                    l7aVar.Z0(true);
                    return;
                }
                return;
        }
    }
}

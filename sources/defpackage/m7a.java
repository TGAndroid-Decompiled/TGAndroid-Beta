package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
public final class m7a implements vhc {
    public final byte a;
    public final p7a b;

    public m7a(p7a p7aVar, byte b) {
        this.a = b;
        this.b = p7aVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        p7a p7aVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = p7aVar.X1;
                f87 f87Var = p7aVar.m2;
                p7aVar.e2 = str;
                byte b2 = p7aVar.i2;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            p7aVar.c1(false, true);
                            p7aVar.Z0(true);
                            return;
                        }
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        gl.r(f87Var);
                        arrayList.clear();
                        arrayList.addAll(zn0.f(p7aVar.h2.id));
                        p7aVar.c1(false, true);
                        p7aVar.Z0(true);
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
                ArrayList arrayList2 = p7aVar.X1;
                if (!TextUtils.isEmpty(p7aVar.e2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    p7aVar.d1(true, true);
                    p7aVar.Z0(true);
                    return;
                }
                return;
        }
    }
}

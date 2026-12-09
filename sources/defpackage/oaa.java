package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
public final class oaa implements glc {
    public final byte a;
    public final raa b;

    public oaa(raa raaVar, byte b) {
        this.a = b;
        this.b = raaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        raa raaVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = raaVar.X1;
                va7 va7Var = raaVar.m2;
                raaVar.e2 = str;
                byte b2 = raaVar.i2;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            raaVar.c1(false, true);
                            raaVar.Z0(true);
                            return;
                        }
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        bm.r(va7Var);
                        arrayList.clear();
                        arrayList.addAll(wo0.f(raaVar.h2.id));
                        raaVar.c1(false, true);
                        raaVar.Z0(true);
                        return;
                    } else {
                        bm.r(va7Var);
                        bm.g3(va7Var, 350L);
                        return;
                    }
                }
                bm.r(va7Var);
                bm.g3(va7Var, 350L);
                return;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = raaVar.X1;
                if (!TextUtils.isEmpty(raaVar.e2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    raaVar.d1(true, true);
                    raaVar.Z0(true);
                    return;
                }
                return;
        }
    }
}

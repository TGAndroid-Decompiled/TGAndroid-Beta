package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
public final class kja implements yvc {
    public final byte a;
    public final nja b;

    public kja(nja njaVar, byte b) {
        this.a = b;
        this.b = njaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        nja njaVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = njaVar.a2;
                zi7 zi7Var = njaVar.p2;
                njaVar.h2 = str;
                byte b2 = njaVar.l2;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            njaVar.c1(false, true);
                            njaVar.Z0(true);
                            return;
                        }
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        cm.r(zi7Var);
                        arrayList.clear();
                        arrayList.addAll(np0.f(njaVar.k2.id));
                        njaVar.c1(false, true);
                        njaVar.Z0(true);
                        return;
                    } else {
                        cm.r(zi7Var);
                        cm.g3(zi7Var, 350L);
                        return;
                    }
                }
                cm.r(zi7Var);
                cm.g3(zi7Var, 350L);
                return;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = njaVar.a2;
                if (!TextUtils.isEmpty(njaVar.h2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    njaVar.d1(true, true);
                    njaVar.Z0(true);
                    return;
                }
                return;
        }
    }
}

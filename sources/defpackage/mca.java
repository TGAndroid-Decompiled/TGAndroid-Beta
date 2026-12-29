package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
public final class mca implements ubf {
    public final byte a;
    public final qca b;

    public mca(qca qcaVar, byte b) {
        this.a = b;
        this.b = qcaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        qca qcaVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = qcaVar.a2;
                oca ocaVar = qcaVar.p2;
                qcaVar.h2 = str;
                byte b2 = qcaVar.l2;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            qcaVar.d1(false, true);
                            qcaVar.a1(true);
                            return;
                        }
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        nm.r(ocaVar);
                        arrayList.clear();
                        arrayList.addAll(mp0.f(qcaVar.k2.id));
                        qcaVar.d1(false, true);
                        qcaVar.a1(true);
                        return;
                    } else {
                        nm.r(ocaVar);
                        nm.i3(ocaVar, 350L);
                        return;
                    }
                }
                nm.r(ocaVar);
                nm.i3(ocaVar, 350L);
                return;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = qcaVar.a2;
                if (!TextUtils.isEmpty(qcaVar.h2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    qcaVar.e1(true, true);
                    qcaVar.a1(true);
                    return;
                }
                return;
        }
    }
}

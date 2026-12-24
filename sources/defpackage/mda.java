package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
public final class mda implements cqc {
    public final byte a;
    public final pda b;

    public mda(pda pdaVar, byte b) {
        this.a = b;
        this.b = pdaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        pda pdaVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = pdaVar.X1;
                ke7 ke7Var = pdaVar.m2;
                pdaVar.e2 = str;
                byte b2 = pdaVar.i2;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            pdaVar.d1(false, true);
                            pdaVar.a1(true);
                            return;
                        }
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        bm.r(ke7Var);
                        arrayList.clear();
                        arrayList.addAll(vo0.f(pdaVar.h2.id));
                        pdaVar.d1(false, true);
                        pdaVar.a1(true);
                        return;
                    } else {
                        bm.r(ke7Var);
                        bm.h3(ke7Var, 350L);
                        return;
                    }
                }
                bm.r(ke7Var);
                bm.h3(ke7Var, 350L);
                return;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = pdaVar.X1;
                if (!TextUtils.isEmpty(pdaVar.e2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    pdaVar.e1(true, true);
                    pdaVar.a1(true);
                    return;
                }
                return;
        }
    }
}

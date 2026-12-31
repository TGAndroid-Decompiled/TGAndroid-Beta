package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class uc7 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public uc7(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                gg7 gg7Var = (gg7) obj2;
                gb7 gb7Var = (gb7) obj;
                if (jxbVar == null) {
                    fmd fmdVar = (fmd) tLObject;
                    gg7Var.Y3(fmdVar, null, null, this.b, 0, this.c, 0, false, false, false);
                    if (gb7Var != null && fmdVar.dialogs.isEmpty()) {
                        pm.h3(gb7Var);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                xka xkaVar = (xka) obj2;
                String str = (String) obj;
                ArrayList arrayList = new ArrayList();
                if (jxbVar == null) {
                    pnd pndVar = (pnd) tLObject;
                    for (int i = 0; i < pndVar.messages.size(); i++) {
                        fac facVar = pndVar.messages.get(i);
                        int i2 = this.b;
                        if (i2 == 0 || facVar.id <= i2) {
                            arrayList.add(new z77(xkaVar.w.k1.getCurrentAccount(), facVar, false, true));
                        }
                    }
                }
                pm.h3(new mga((qb9) xkaVar, this.c, arrayList, (Serializable) str, (byte) 5));
                return;
            default:
                pm.h3(new o01(tLObject, (li9) obj2, this.b, this.c, (String) obj));
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class ee7 implements RequestDelegate {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final s8d d;
    public final ss7 e;
    public final Object f;

    public ee7(gg7 gg7Var, int i, iqb iqbVar, s8d s8dVar, boolean z) {
        this.e = gg7Var;
        this.b = i;
        this.f = iqbVar;
        this.d = s8dVar;
        this.c = z;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        long j;
        byte b = this.a;
        Object obj = this.f;
        ss7 ss7Var = this.e;
        switch (b) {
            case 0:
                gg7 gg7Var = (gg7) ss7Var;
                iqb iqbVar = (iqb) obj;
                gg7Var.getClass();
                if (jxbVar == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    wi7 messagesStorage = gg7Var.getMessagesStorage();
                    if (iqbVar != null) {
                        j = -iqbVar.id;
                    } else {
                        j = this.d.id;
                    }
                    messagesStorage.k2(j, arrayList, !this.c, -1, 0, false, null);
                    gg7Var.d4((g8d) tLObject, false);
                    return;
                }
                return;
            default:
                pm.h3(new j75((pe8) ss7Var, (String) obj, this.b, tLObject, this.c, this.d));
                return;
        }
    }

    public ee7(pe8 pe8Var, String str, int i, boolean z, s8d s8dVar) {
        this.e = pe8Var;
        this.f = str;
        this.b = i;
        this.c = z;
        this.d = s8dVar;
    }
}

package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ph2 implements Runnable {
    public final byte a;
    public final qh2 b;
    public final String c;

    public ph2(qh2 qh2Var, String str, byte b) {
        this.a = b;
        this.b = qh2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        cp1 cp1Var;
        boolean z;
        long j;
        switch (this.a) {
            case 0:
                qh2 qh2Var = this.b;
                qh2Var.getClass();
                ol.d3(new ph2(qh2Var, this.c, (byte) 1));
                return;
            default:
                qh2 qh2Var2 = this.b;
                qh2Var2.n = null;
                rh2 rh2Var = qh2Var2.E;
                TLRPC.Chat chat = rh2Var.n;
                int i = rh2Var.e1;
                if (!ne2.T(chat) && rh2Var.r != null) {
                    arrayList = new ArrayList(rh2Var.r.participants.participants);
                } else {
                    arrayList = null;
                }
                if (i == 1) {
                    arrayList2 = new ArrayList(rh2Var.getContactsController().f0);
                } else {
                    arrayList2 = null;
                }
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    qh2Var2.s = false;
                    cp1Var = null;
                } else {
                    cp1Var = new cp1(qh2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                c1a c1aVar = qh2Var2.h;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (ne2.T(rh2Var.n)) {
                    j = rh2Var.N;
                } else {
                    j = 0;
                }
                c1aVar.h(str, z, false, true, false, false, j, false, rh2Var.O, 1, 0L, cp1Var);
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fk2 implements Runnable {
    public final byte a;
    public final gk2 b;
    public final String c;

    public fk2(gk2 gk2Var, String str, byte b) {
        this.a = b;
        this.b = gk2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        xq1 xq1Var;
        boolean z;
        long j;
        switch (this.a) {
            case 0:
                gk2 gk2Var = this.b;
                gk2Var.getClass();
                an.h3(new fk2(gk2Var, this.c, (byte) 1));
                return;
            default:
                gk2 gk2Var2 = this.b;
                gk2Var2.n = null;
                hk2 hk2Var = gk2Var2.H;
                TLRPC.Chat chat = hk2Var.n;
                int i = hk2Var.h1;
                if (!yg2.T(chat) && hk2Var.r != null) {
                    arrayList = new ArrayList(hk2Var.r.participants.participants);
                } else {
                    arrayList = null;
                }
                if (i == 1) {
                    arrayList2 = new ArrayList(hk2Var.getContactsController().i0);
                } else {
                    arrayList2 = null;
                }
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    gk2Var2.s = false;
                    xq1Var = null;
                } else {
                    xq1Var = new xq1(gk2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                oda odaVar = gk2Var2.h;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (yg2.T(hk2Var.n)) {
                    j = hk2Var.Q;
                } else {
                    j = 0;
                }
                odaVar.h(str, z, false, true, false, false, j, false, hk2Var.R, 1, 0L, xq1Var);
                return;
        }
    }
}

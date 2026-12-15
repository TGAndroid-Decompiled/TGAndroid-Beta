package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hi2 implements Runnable {
    public final byte a;
    public final ii2 b;
    public final String c;

    public hi2(ii2 ii2Var, String str, byte b) {
        this.a = b;
        this.b = ii2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        kp1 kp1Var;
        boolean z;
        long j;
        switch (this.a) {
            case 0:
                ii2 ii2Var = this.b;
                ii2Var.getClass();
                bm.f3(new hi2(ii2Var, this.c, (byte) 1));
                return;
            default:
                ii2 ii2Var2 = this.b;
                ii2Var2.n = null;
                ji2 ji2Var = ii2Var2.E;
                TLRPC.Chat chat = ji2Var.n;
                int i = ji2Var.e1;
                if (!bf2.T(chat) && ji2Var.r != null) {
                    arrayList = new ArrayList(ji2Var.r.participants.participants);
                } else {
                    arrayList = null;
                }
                if (i == 1) {
                    arrayList2 = new ArrayList(ji2Var.getContactsController().f0);
                } else {
                    arrayList2 = null;
                }
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    ii2Var2.s = false;
                    kp1Var = null;
                } else {
                    kp1Var = new kp1(ii2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                p4a p4aVar = ii2Var2.h;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (bf2.T(ji2Var.n)) {
                    j = ji2Var.N;
                } else {
                    j = 0;
                }
                p4aVar.h(str, z, false, true, false, false, j, false, ji2Var.O, 1, 0L, kp1Var);
                return;
        }
    }
}

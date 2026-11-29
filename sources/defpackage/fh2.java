package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fh2 implements Runnable {
    public final byte a;
    public final gh2 b;
    public final String c;

    public fh2(gh2 gh2Var, String str, byte b) {
        this.a = b;
        this.b = gh2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        bp1 bp1Var;
        boolean z;
        long j;
        switch (this.a) {
            case 0:
                gh2 gh2Var = this.b;
                gh2Var.getClass();
                hm.c3(new fh2(gh2Var, this.c, (byte) 1));
                return;
            default:
                gh2 gh2Var2 = this.b;
                gh2Var2.n = null;
                hh2 hh2Var = gh2Var2.E;
                TLRPC.Chat chat = hh2Var.n;
                int i = hh2Var.e1;
                if (!de2.T(chat) && hh2Var.r != null) {
                    arrayList = new ArrayList(hh2Var.r.participants.participants);
                } else {
                    arrayList = null;
                }
                if (i == 1) {
                    arrayList2 = new ArrayList(hh2Var.getContactsController().f0);
                } else {
                    arrayList2 = null;
                }
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    gh2Var2.s = false;
                    bp1Var = null;
                } else {
                    bp1Var = new bp1(gh2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                ky9 ky9Var = gh2Var2.h;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (de2.T(hh2Var.n)) {
                    j = hh2Var.N;
                } else {
                    j = 0;
                }
                ky9Var.h(str, z, false, true, false, false, j, false, hh2Var.O, 1, 0L, bp1Var);
                return;
        }
    }
}

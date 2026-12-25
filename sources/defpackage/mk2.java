package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class mk2 implements Runnable {
    public final byte a;
    public final nk2 b;
    public final String c;

    public mk2(nk2 nk2Var, String str, byte b) {
        this.a = b;
        this.b = nk2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        br1 br1Var;
        boolean z;
        long j;
        switch (this.a) {
            case 0:
                nk2 nk2Var = this.b;
                nk2Var.getClass();
                cn.g3(new mk2(nk2Var, this.c, (byte) 1));
                return;
            default:
                nk2 nk2Var2 = this.b;
                nk2Var2.n = null;
                ok2 ok2Var = nk2Var2.H;
                TLRPC.Chat chat = ok2Var.n;
                int i = ok2Var.h1;
                if (!fh2.T(chat) && ok2Var.r != null) {
                    arrayList = new ArrayList(ok2Var.r.participants.participants);
                } else {
                    arrayList = null;
                }
                if (i == 1) {
                    arrayList2 = new ArrayList(ok2Var.getContactsController().i0);
                } else {
                    arrayList2 = null;
                }
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    nk2Var2.s = false;
                    br1Var = null;
                } else {
                    br1Var = new br1(nk2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                wca wcaVar = nk2Var2.h;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (fh2.T(ok2Var.n)) {
                    j = ok2Var.Q;
                } else {
                    j = 0;
                }
                wcaVar.h(str, z, false, true, false, false, j, false, ok2Var.R, 1, 0L, br1Var);
                return;
        }
    }
}

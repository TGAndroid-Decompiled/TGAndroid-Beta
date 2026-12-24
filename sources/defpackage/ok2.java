package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ok2 implements Runnable {
    public final byte a;
    public final pk2 b;
    public final String c;

    public ok2(pk2 pk2Var, String str, byte b) {
        this.a = b;
        this.b = pk2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        dr1 dr1Var;
        boolean z;
        long j;
        switch (this.a) {
            case 0:
                pk2 pk2Var = this.b;
                pk2Var.getClass();
                cn.g3(new ok2(pk2Var, this.c, (byte) 1));
                return;
            default:
                pk2 pk2Var2 = this.b;
                pk2Var2.n = null;
                qk2 qk2Var = pk2Var2.H;
                TLRPC.Chat chat = qk2Var.n;
                int i = qk2Var.h1;
                if (!hh2.T(chat) && qk2Var.r != null) {
                    arrayList = new ArrayList(qk2Var.r.participants.participants);
                } else {
                    arrayList = null;
                }
                if (i == 1) {
                    arrayList2 = new ArrayList(qk2Var.getContactsController().i0);
                } else {
                    arrayList2 = null;
                }
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    pk2Var2.s = false;
                    dr1Var = null;
                } else {
                    dr1Var = new dr1(pk2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                wda wdaVar = pk2Var2.h;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (hh2.T(qk2Var.n)) {
                    j = qk2Var.Q;
                } else {
                    j = 0;
                }
                wdaVar.h(str, z, false, true, false, false, j, false, qk2Var.R, 1, 0L, dr1Var);
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qh2 implements Runnable {
    public final byte a;
    public final rh2 b;
    public final String c;

    public qh2(rh2 rh2Var, String str, byte b) {
        this.a = b;
        this.b = rh2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ep1 ep1Var;
        boolean z;
        long j;
        switch (this.a) {
            case 0:
                rh2 rh2Var = this.b;
                rh2Var.getClass();
                pl.e3(new qh2(rh2Var, this.c, (byte) 1));
                return;
            default:
                rh2 rh2Var2 = this.b;
                rh2Var2.n = null;
                sh2 sh2Var = rh2Var2.E;
                TLRPC.Chat chat = sh2Var.n;
                int i = sh2Var.e1;
                if (!oe2.T(chat) && sh2Var.r != null) {
                    arrayList = new ArrayList(sh2Var.r.participants.participants);
                } else {
                    arrayList = null;
                }
                if (i == 1) {
                    arrayList2 = new ArrayList(sh2Var.getContactsController().f0);
                } else {
                    arrayList2 = null;
                }
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    rh2Var2.s = false;
                    ep1Var = null;
                } else {
                    ep1Var = new ep1(rh2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                c1a c1aVar = rh2Var2.h;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (oe2.T(sh2Var.n)) {
                    j = sh2Var.N;
                } else {
                    j = 0;
                }
                c1aVar.h(str, z, false, true, false, false, j, false, sh2Var.O, 1, 0L, ep1Var);
                return;
        }
    }
}

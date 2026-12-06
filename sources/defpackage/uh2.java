package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class uh2 implements Runnable {
    public final byte a;
    public final vh2 b;
    public final String c;

    public uh2(vh2 vh2Var, String str, byte b) {
        this.a = b;
        this.b = vh2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        jp1 jp1Var;
        boolean z;
        long j;
        switch (this.a) {
            case 0:
                vh2 vh2Var = this.b;
                vh2Var.getClass();
                ul.e3(new uh2(vh2Var, this.c, (byte) 1));
                return;
            default:
                vh2 vh2Var2 = this.b;
                vh2Var2.n = null;
                wh2 wh2Var = vh2Var2.E;
                TLRPC.Chat chat = wh2Var.n;
                int i = wh2Var.e1;
                if (!se2.T(chat) && wh2Var.r != null) {
                    arrayList = new ArrayList(wh2Var.r.participants.participants);
                } else {
                    arrayList = null;
                }
                if (i == 1) {
                    arrayList2 = new ArrayList(wh2Var.getContactsController().f0);
                } else {
                    arrayList2 = null;
                }
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    vh2Var2.s = false;
                    jp1Var = null;
                } else {
                    jp1Var = new jp1(vh2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                u2a u2aVar = vh2Var2.h;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (se2.T(wh2Var.n)) {
                    j = wh2Var.N;
                } else {
                    j = 0;
                }
                u2aVar.h(str, z, false, true, false, false, j, false, wh2Var.O, 1, 0L, jp1Var);
                return;
        }
    }
}

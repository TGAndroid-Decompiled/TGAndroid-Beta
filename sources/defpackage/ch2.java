package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ch2 implements Runnable {
    public final byte a;
    public final dh2 b;
    public final String c;

    public ch2(dh2 dh2Var, String str, byte b) {
        this.a = b;
        this.b = dh2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        po1 po1Var;
        boolean z;
        long j;
        switch (this.a) {
            case 0:
                dh2 dh2Var = this.b;
                dh2Var.getClass();
                gl.d3(new ch2(dh2Var, this.c, (byte) 1));
                return;
            default:
                dh2 dh2Var2 = this.b;
                dh2Var2.n = null;
                eh2 eh2Var = dh2Var2.E;
                TLRPC.Chat chat = eh2Var.n;
                int i = eh2Var.e1;
                if (!ae2.T(chat) && eh2Var.r != null) {
                    arrayList = new ArrayList(eh2Var.r.participants.participants);
                } else {
                    arrayList = null;
                }
                if (i == 1) {
                    arrayList2 = new ArrayList(eh2Var.getContactsController().f0);
                } else {
                    arrayList2 = null;
                }
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    dh2Var2.s = false;
                    po1Var = null;
                } else {
                    po1Var = new po1(dh2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                i0a i0aVar = dh2Var2.h;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (ae2.T(eh2Var.n)) {
                    j = eh2Var.N;
                } else {
                    j = 0;
                }
                i0aVar.h(str, z, false, true, false, false, j, false, eh2Var.O, 1, 0L, po1Var);
                return;
        }
    }
}

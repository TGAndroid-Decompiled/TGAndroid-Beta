package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jg2 implements Runnable {
    public final byte a;
    public final kg2 b;
    public final String c;

    public jg2(kg2 kg2Var, String str, byte b) {
        this.a = b;
        this.b = kg2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        co1 co1Var;
        boolean z;
        long j;
        switch (this.a) {
            case 0:
                kg2 kg2Var = this.b;
                kg2Var.getClass();
                hl.d3(new jg2(kg2Var, this.c, (byte) 1));
                return;
            default:
                kg2 kg2Var2 = this.b;
                kg2Var2.n = null;
                lg2 lg2Var = kg2Var2.E;
                TLRPC.Chat chat = lg2Var.n;
                int i = lg2Var.e1;
                if (!gd2.T(chat) && lg2Var.r != null) {
                    arrayList = new ArrayList(lg2Var.r.participants.participants);
                } else {
                    arrayList = null;
                }
                if (i == 1) {
                    arrayList2 = new ArrayList(lg2Var.getContactsController().f0);
                } else {
                    arrayList2 = null;
                }
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    kg2Var2.s = false;
                    co1Var = null;
                } else {
                    co1Var = new co1(kg2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                jz9 jz9Var = kg2Var2.h;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (gd2.T(lg2Var.n)) {
                    j = lg2Var.N;
                } else {
                    j = 0;
                }
                jz9Var.h(str, z, false, true, false, false, j, false, lg2Var.O, 1, 0L, co1Var);
                return;
        }
    }
}

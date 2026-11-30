package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ig2 implements Runnable {
    public final byte a;
    public final jg2 b;
    public final String c;

    public ig2(jg2 jg2Var, String str, byte b) {
        this.a = b;
        this.b = jg2Var;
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
                jg2 jg2Var = this.b;
                jg2Var.getClass();
                gl.d3(new ig2(jg2Var, this.c, (byte) 1));
                return;
            default:
                jg2 jg2Var2 = this.b;
                jg2Var2.n = null;
                kg2 kg2Var = jg2Var2.E;
                TLRPC.Chat chat = kg2Var.n;
                int i = kg2Var.e1;
                if (!fd2.T(chat) && kg2Var.r != null) {
                    arrayList = new ArrayList(kg2Var.r.participants.participants);
                } else {
                    arrayList = null;
                }
                if (i == 1) {
                    arrayList2 = new ArrayList(kg2Var.getContactsController().f0);
                } else {
                    arrayList2 = null;
                }
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    jg2Var2.s = false;
                    co1Var = null;
                } else {
                    co1Var = new co1(jg2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                cy9 cy9Var = jg2Var2.h;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (fd2.T(kg2Var.n)) {
                    j = kg2Var.N;
                } else {
                    j = 0;
                }
                cy9Var.h(str, z, false, true, false, false, j, false, kg2Var.O, 1, 0L, co1Var);
                return;
        }
    }
}

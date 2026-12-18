package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class kj2 implements Runnable {
    public final byte a;
    public final lj2 b;
    public final String c;

    public kj2(lj2 lj2Var, String str, byte b) {
        this.a = b;
        this.b = lj2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        eq1 eq1Var;
        boolean z;
        long j;
        switch (this.a) {
            case 0:
                lj2 lj2Var = this.b;
                lj2Var.getClass();
                cm.f3(new kj2(lj2Var, this.c, (byte) 1));
                return;
            default:
                lj2 lj2Var2 = this.b;
                lj2Var2.n = null;
                mj2 mj2Var = lj2Var2.H;
                TLRPC.Chat chat = mj2Var.n;
                int i = mj2Var.h1;
                if (!dg2.T(chat) && mj2Var.r != null) {
                    arrayList = new ArrayList(mj2Var.r.participants.participants);
                } else {
                    arrayList = null;
                }
                if (i == 1) {
                    arrayList2 = new ArrayList(mj2Var.getContactsController().i0);
                } else {
                    arrayList2 = null;
                }
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    lj2Var2.s = false;
                    eq1Var = null;
                } else {
                    eq1Var = new eq1(lj2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                ica icaVar = lj2Var2.h;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (dg2.T(mj2Var.n)) {
                    j = mj2Var.Q;
                } else {
                    j = 0;
                }
                icaVar.h(str, z, false, true, false, false, j, false, mj2Var.R, 1, 0L, eq1Var);
                return;
        }
    }
}

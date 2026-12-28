package defpackage;

import java.util.ArrayList;
public final class sh2 implements Runnable {
    public final byte a;
    public final th2 b;
    public final String c;

    public sh2(th2 th2Var, String str, byte b) {
        this.a = b;
        this.b = th2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        mp1 mp1Var;
        boolean z;
        long j;
        switch (this.a) {
            case 0:
                th2 th2Var = this.b;
                th2Var.getClass();
                nm.h3(new sh2(th2Var, this.c, (byte) 1));
                return;
            default:
                th2 th2Var2 = this.b;
                th2Var2.n = null;
                uh2 uh2Var = th2Var2.H;
                tub tubVar = uh2Var.n;
                int i = uh2Var.h1;
                if (!pe2.T(tubVar) && uh2Var.r != null) {
                    arrayList = new ArrayList(uh2Var.r.participants.participants);
                } else {
                    arrayList = null;
                }
                if (i == 1) {
                    arrayList2 = new ArrayList(uh2Var.getContactsController().i0);
                } else {
                    arrayList2 = null;
                }
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    th2Var2.s = false;
                    mp1Var = null;
                } else {
                    mp1Var = new mp1(th2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                v3a v3aVar = th2Var2.h;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (pe2.T(uh2Var.n)) {
                    j = uh2Var.Q;
                } else {
                    j = 0;
                }
                v3aVar.h(str, z, false, true, false, false, j, false, uh2Var.R, 1, 0L, mp1Var);
                return;
        }
    }
}

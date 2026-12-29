package defpackage;

import java.util.ArrayList;
public final class th2 implements Runnable {
    public final byte a;
    public final uh2 b;
    public final String c;

    public th2(uh2 uh2Var, String str, byte b) {
        this.a = b;
        this.b = uh2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        qp1 qp1Var;
        boolean z;
        long j;
        switch (this.a) {
            case 0:
                uh2 uh2Var = this.b;
                uh2Var.getClass();
                nm.h3(new th2(uh2Var, this.c, (byte) 1));
                return;
            default:
                uh2 uh2Var2 = this.b;
                uh2Var2.n = null;
                vh2 vh2Var = uh2Var2.H;
                bxb bxbVar = vh2Var.n;
                int i = vh2Var.h1;
                if (!qe2.T(bxbVar) && vh2Var.r != null) {
                    arrayList = new ArrayList(vh2Var.r.participants.participants);
                } else {
                    arrayList = null;
                }
                if (i == 1) {
                    arrayList2 = new ArrayList(vh2Var.getContactsController().i0);
                } else {
                    arrayList2 = null;
                }
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    uh2Var2.s = false;
                    qp1Var = null;
                } else {
                    qp1Var = new qp1(uh2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                q5a q5aVar = uh2Var2.h;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (qe2.T(vh2Var.n)) {
                    j = vh2Var.Q;
                } else {
                    j = 0;
                }
                q5aVar.h(str, z, false, true, false, false, j, false, vh2Var.R, 1, 0L, qp1Var);
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
public final class gg2 implements Runnable {
    public final byte a;
    public final hg2 b;
    public final String c;

    public gg2(hg2 hg2Var, String str, byte b) {
        this.a = b;
        this.b = hg2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        wo1 wo1Var;
        boolean z;
        long j;
        switch (this.a) {
            case 0:
                hg2 hg2Var = this.b;
                hg2Var.getClass();
                pm.h3(new gg2(hg2Var, this.c, (byte) 1));
                return;
            default:
                hg2 hg2Var2 = this.b;
                hg2Var2.n = null;
                ig2 ig2Var = hg2Var2.H;
                iqb iqbVar = ig2Var.n;
                int i = ig2Var.h1;
                if (!gd2.T(iqbVar) && ig2Var.r != null) {
                    arrayList = new ArrayList(ig2Var.r.participants.participants);
                } else {
                    arrayList = null;
                }
                if (i == 1) {
                    arrayList2 = new ArrayList(ig2Var.getContactsController().i0);
                } else {
                    arrayList2 = null;
                }
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    hg2Var2.s = false;
                    wo1Var = null;
                } else {
                    wo1Var = new wo1(hg2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                sz9 sz9Var = hg2Var2.h;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (gd2.T(ig2Var.n)) {
                    j = ig2Var.Q;
                } else {
                    j = 0;
                }
                sz9Var.h(str, z, false, true, false, false, j, false, ig2Var.R, 1, 0L, wo1Var);
                return;
        }
    }
}

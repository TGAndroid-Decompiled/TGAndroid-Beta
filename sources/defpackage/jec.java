package defpackage;

import java.util.ArrayList;
public final class jec implements Runnable {
    public final byte a;
    public final afc b;
    public final long c;

    public jec(afc afcVar, long j, byte b) {
        this.a = b;
        this.b = afcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        afc afcVar = this.b;
        switch (b) {
            case 0:
                ov7.f(afcVar.currentAccount).k(133, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) afcVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        xa7 xa7Var = (xa7) arrayList.get(i);
                        if (xa7Var != null && xa7Var.k != null) {
                            arrayList2.add(afcVar.getMessagesStorage().e0(xa7Var.f1(), xa7.B0(xa7Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    bm.f3(new fy6(afcVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

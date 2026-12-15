package defpackage;

import java.util.ArrayList;
public final class qec implements Runnable {
    public final byte a;
    public final hfc b;
    public final long c;

    public qec(hfc hfcVar, long j, byte b) {
        this.a = b;
        this.b = hfcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        hfc hfcVar = this.b;
        switch (b) {
            case 0:
                rv7.f(hfcVar.currentAccount).k(133, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) hfcVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        ab7 ab7Var = (ab7) arrayList.get(i);
                        if (ab7Var != null && ab7Var.k != null) {
                            arrayList2.add(hfcVar.getMessagesStorage().e0(ab7Var.f1(), ab7.B0(ab7Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    bm.f3(new iy6(hfcVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
public final class qpc implements Runnable {
    public final byte a;
    public final hqc b;
    public final long c;

    public qpc(hqc hqcVar, long j, byte b) {
        this.a = b;
        this.b = hqcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        hqc hqcVar = this.b;
        switch (b) {
            case 0:
                j38.f(hqcVar.currentAccount).k(133, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) hqcVar.n.X.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        fi7 fi7Var = (fi7) arrayList.get(i);
                        if (fi7Var != null && fi7Var.k != null) {
                            arrayList2.add(hqcVar.getMessagesStorage().e0(fi7Var.i1(), fi7.E0(fi7Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    cn.g3(new o57(hqcVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
public final class lbf implements Runnable {
    public final byte a;
    public final ecf b;
    public final long c;

    public lbf(ecf ecfVar, long j, byte b) {
        this.a = b;
        this.b = ecfVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ecf ecfVar = this.b;
        switch (b) {
            case 0:
                ws7.f(ecfVar.currentAccount).k(133, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) ecfVar.n.X.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        z77 z77Var = (z77) arrayList.get(i);
                        if (z77Var != null && z77Var.k != null) {
                            arrayList2.add(ecfVar.getMessagesStorage().g0(z77Var.j1(), z77.E0(z77Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    pm.h3(new ft6(ecfVar, arrayList2, arrayList, (byte) 6));
                    return;
                }
                return;
        }
    }
}

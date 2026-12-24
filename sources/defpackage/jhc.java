package defpackage;

import java.util.ArrayList;
public final class jhc implements Runnable {
    public final byte a;
    public final aic b;
    public final long c;

    public jhc(aic aicVar, long j, byte b) {
        this.a = b;
        this.b = aicVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        aic aicVar = this.b;
        switch (b) {
            case 0:
                xw7.f(aicVar.currentAccount).k(133, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) aicVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        fc7 fc7Var = (fc7) arrayList.get(i);
                        if (fc7Var != null && fc7Var.k != null) {
                            arrayList2.add(aicVar.getMessagesStorage().e0(fc7Var.i1(), fc7.E0(fc7Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    bm.g3(new lz6(aicVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

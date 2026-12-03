package defpackage;

import java.util.ArrayList;
public final class jac implements Runnable {
    public final byte a;
    public final zac b;
    public final long c;

    public jac(zac zacVar, long j, byte b) {
        this.a = b;
        this.b = zacVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        zac zacVar = this.b;
        switch (b) {
            case 0:
                es7.f(zacVar.currentAccount).k(131, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) zacVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        u87 u87Var = (u87) arrayList.get(i);
                        if (u87Var != null && u87Var.k != null) {
                            arrayList2.add(zacVar.getMessagesStorage().e0(u87Var.f1(), u87.B0(u87Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    pl.e3(new bw6(zacVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

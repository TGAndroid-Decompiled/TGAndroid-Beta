package defpackage;

import java.util.ArrayList;
public final class q9c implements Runnable {
    public final byte a;
    public final gac b;
    public final long c;

    public q9c(gac gacVar, long j, byte b) {
        this.a = b;
        this.b = gacVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        gac gacVar = this.b;
        switch (b) {
            case 0:
                or7.f(gacVar.currentAccount).k(131, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) gacVar.n.S.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        z77 z77Var = (z77) arrayList.get(i);
                        if (z77Var != null && z77Var.k != null) {
                            arrayList2.add(gacVar.getMessagesStorage().e0(z77Var.e1(), z77.B0(z77Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    gl.d3(new gv6(gacVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

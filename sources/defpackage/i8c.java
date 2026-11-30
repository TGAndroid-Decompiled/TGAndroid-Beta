package defpackage;

import java.util.ArrayList;
public final class i8c implements Runnable {
    public final byte a;
    public final y8c b;
    public final long c;

    public i8c(y8c y8cVar, long j, byte b) {
        this.a = b;
        this.b = y8cVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        y8c y8cVar = this.b;
        switch (b) {
            case 0:
                lq7.f(y8cVar.currentAccount).k(131, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) y8cVar.n.S.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        a77 a77Var = (a77) arrayList.get(i);
                        if (a77Var != null && a77Var.k != null) {
                            arrayList2.add(y8cVar.getMessagesStorage().e0(a77Var.e1(), a77.B0(a77Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    hl.d3(new ju6(y8cVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
public final class ccc implements Runnable {
    public final byte a;
    public final tcc b;
    public final long c;

    public ccc(tcc tccVar, long j, byte b) {
        this.a = b;
        this.b = tccVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        tcc tccVar = this.b;
        switch (b) {
            case 0:
                yt7.f(tccVar.currentAccount).k(133, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) tccVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        k97 k97Var = (k97) arrayList.get(i);
                        if (k97Var != null && k97Var.k != null) {
                            arrayList2.add(tccVar.getMessagesStorage().e0(k97Var.f1(), k97.B0(k97Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    ul.e3(new rw6(tccVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

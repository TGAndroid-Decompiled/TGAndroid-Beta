package defpackage;

import java.util.ArrayList;
public final class jhc implements Runnable {
    public final byte a;
    public final bic b;
    public final long c;

    public jhc(bic bicVar, long j, byte b) {
        this.a = b;
        this.b = bicVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        bic bicVar = this.b;
        switch (b) {
            case 0:
                xw7.f(bicVar.currentAccount).k(133, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) bicVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        fc7 fc7Var = (fc7) arrayList.get(i);
                        if (fc7Var != null && fc7Var.k != null) {
                            arrayList2.add(bicVar.getMessagesStorage().e0(fc7Var.i1(), fc7.E0(fc7Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    bm.g3(new lz6(bicVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
public final class uec implements Runnable {
    public final byte a;
    public final lfc b;
    public final long c;

    public uec(lfc lfcVar, long j, byte b) {
        this.a = b;
        this.b = lfcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        lfc lfcVar = this.b;
        switch (b) {
            case 0:
                uv7.f(lfcVar.currentAccount).k(133, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) lfcVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        db7 db7Var = (db7) arrayList.get(i);
                        if (db7Var != null && db7Var.k != null) {
                            arrayList2.add(lfcVar.getMessagesStorage().e0(db7Var.f1(), db7.B0(db7Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    bm.f3(new ly6(lfcVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

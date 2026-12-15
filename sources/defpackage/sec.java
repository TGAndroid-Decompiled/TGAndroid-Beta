package defpackage;

import java.util.ArrayList;
public final class sec implements Runnable {
    public final byte a;
    public final jfc b;
    public final long c;

    public sec(jfc jfcVar, long j, byte b) {
        this.a = b;
        this.b = jfcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        jfc jfcVar = this.b;
        switch (b) {
            case 0:
                sv7.f(jfcVar.currentAccount).k(133, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) jfcVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        bb7 bb7Var = (bb7) arrayList.get(i);
                        if (bb7Var != null && bb7Var.k != null) {
                            arrayList2.add(jfcVar.getMessagesStorage().e0(bb7Var.f1(), bb7.B0(bb7Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    bm.f3(new jy6(jfcVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

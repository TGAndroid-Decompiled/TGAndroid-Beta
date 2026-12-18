package defpackage;

import java.util.ArrayList;
public final class knc implements Runnable {
    public final byte a;
    public final boc b;
    public final long c;

    public knc(boc bocVar, long j, byte b) {
        this.a = b;
        this.b = bocVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        boc bocVar = this.b;
        switch (b) {
            case 0:
                v18.f(bocVar.currentAccount).k(133, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) bocVar.n.X.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        ug7 ug7Var = (ug7) arrayList.get(i);
                        if (ug7Var != null && ug7Var.k != null) {
                            arrayList2.add(bocVar.getMessagesStorage().e0(ug7Var.f1(), ug7.B0(ug7Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    cm.f3(new e47(bocVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

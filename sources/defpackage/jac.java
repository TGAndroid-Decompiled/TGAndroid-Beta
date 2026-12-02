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
                ArrayList arrayList = (ArrayList) zacVar.n.S.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        t87 t87Var = (t87) arrayList.get(i);
                        if (t87Var != null && t87Var.k != null) {
                            arrayList2.add(zacVar.getMessagesStorage().e0(t87Var.e1(), t87.B0(t87Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    ol.d3(new aw6(zacVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

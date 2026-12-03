package defpackage;

import java.util.ArrayList;
public final class iac implements Runnable {
    public final byte a;
    public final yac b;
    public final long c;

    public iac(yac yacVar, long j, byte b) {
        this.a = b;
        this.b = yacVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        yac yacVar = this.b;
        switch (b) {
            case 0:
                ds7.f(yacVar.currentAccount).k(131, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) yacVar.n.S.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        s87 s87Var = (s87) arrayList.get(i);
                        if (s87Var != null && s87Var.k != null) {
                            arrayList2.add(yacVar.getMessagesStorage().e0(s87Var.e1(), s87.B0(s87Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    ol.d3(new zv6(yacVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

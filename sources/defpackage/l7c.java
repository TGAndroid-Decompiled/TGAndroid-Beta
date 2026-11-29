package defpackage;

import java.util.ArrayList;
public final class l7c implements Runnable {
    public final byte a;
    public final b8c b;
    public final long c;

    public l7c(b8c b8cVar, long j, byte b) {
        this.a = b;
        this.b = b8cVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        b8c b8cVar = this.b;
        switch (b) {
            case 0:
                op7.f(b8cVar.currentAccount).k(131, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) b8cVar.n.S.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        s67 s67Var = (s67) arrayList.get(i);
                        if (s67Var != null && s67Var.k != null) {
                            arrayList2.add(b8cVar.getMessagesStorage().e0(s67Var.e1(), s67.B0(s67Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    hm.c3(new bu6(b8cVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

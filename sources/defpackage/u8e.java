package defpackage;

import java.util.ArrayList;
public final class u8e implements Runnable {
    public final byte a;
    public final l9e b;
    public final long c;

    public u8e(l9e l9eVar, long j, byte b) {
        this.a = b;
        this.b = l9eVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        l9e l9eVar = this.b;
        switch (b) {
            case 0:
                e38.f(l9eVar.currentAccount).k(133, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) l9eVar.n.X.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        vh7 vh7Var = (vh7) arrayList.get(i);
                        if (vh7Var != null && vh7Var.k != null) {
                            arrayList2.add(l9eVar.getMessagesStorage().f0(vh7Var.i1(), vh7.E0(vh7Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    an.h3(new h57(l9eVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

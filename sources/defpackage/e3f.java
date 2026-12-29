package defpackage;

import java.util.ArrayList;
public final class e3f implements Runnable {
    public final byte a;
    public final x3f b;
    public final long c;

    public e3f(x3f x3fVar, long j, byte b) {
        this.a = b;
        this.b = x3fVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        x3f x3fVar = this.b;
        switch (b) {
            case 0:
                ex7.f(x3fVar.currentAccount).k(133, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) x3fVar.n.X.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        dc7 dc7Var = (dc7) arrayList.get(i);
                        if (dc7Var != null && dc7Var.k != null) {
                            arrayList2.add(x3fVar.getMessagesStorage().g0(dc7Var.j1(), dc7.E0(dc7Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    nm.h3(new qz6(x3fVar, arrayList2, arrayList, (byte) 6));
                    return;
                }
                return;
        }
    }
}

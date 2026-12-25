package defpackage;

import java.util.ArrayList;
public final class hoc implements Runnable {
    public final byte a;
    public final yoc b;
    public final long c;

    public hoc(yoc yocVar, long j, byte b) {
        this.a = b;
        this.b = yocVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        yoc yocVar = this.b;
        switch (b) {
            case 0:
                v28.f(yocVar.currentAccount).k(133, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) yocVar.n.X.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        qh7 qh7Var = (qh7) arrayList.get(i);
                        if (qh7Var != null && qh7Var.k != null) {
                            arrayList2.add(yocVar.getMessagesStorage().e0(qh7Var.i1(), qh7.E0(qh7Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    cn.g3(new z47(yocVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

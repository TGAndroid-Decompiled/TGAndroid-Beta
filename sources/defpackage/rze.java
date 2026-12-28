package defpackage;

import java.util.ArrayList;
public final class rze implements Runnable {
    public final byte a;
    public final i0f b;
    public final long c;

    public rze(i0f i0fVar, long j, byte b) {
        this.a = b;
        this.b = i0fVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        i0f i0fVar = this.b;
        switch (b) {
            case 0:
                yv7.f(i0fVar.currentAccount).k(133, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) i0fVar.n.X.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        xa7 xa7Var = (xa7) arrayList.get(i);
                        if (xa7Var != null && xa7Var.k != null) {
                            arrayList2.add(i0fVar.getMessagesStorage().f0(xa7Var.j1(), xa7.E0(xa7Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    nm.h3(new jy6(i0fVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

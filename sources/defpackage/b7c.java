package defpackage;

import java.util.ArrayList;
public final class b7c implements Runnable {
    public final byte a;
    public final r7c b;
    public final long c;

    public b7c(r7c r7cVar, long j, byte b) {
        this.a = b;
        this.b = r7cVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        r7c r7cVar = this.b;
        switch (b) {
            case 0:
                ep7.f(r7cVar.currentAccount).k(131, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) r7cVar.n.S.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        y57 y57Var = (y57) arrayList.get(i);
                        if (y57Var != null && y57Var.k != null) {
                            arrayList2.add(r7cVar.getMessagesStorage().e0(y57Var.e1(), y57.B0(y57Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    gl.d3(new ht6(r7cVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
public final class k9c implements Runnable {
    public final byte a;
    public final aac b;
    public final long c;

    public k9c(aac aacVar, long j, byte b) {
        this.a = b;
        this.b = aacVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        aac aacVar = this.b;
        switch (b) {
            case 0:
                kr7.f(aacVar.currentAccount).k(131, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) aacVar.n.S.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        z77 z77Var = (z77) arrayList.get(i);
                        if (z77Var != null && z77Var.k != null) {
                            arrayList2.add(aacVar.getMessagesStorage().e0(z77Var.e1(), z77.B0(z77Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    gl.d3(new gv6(aacVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

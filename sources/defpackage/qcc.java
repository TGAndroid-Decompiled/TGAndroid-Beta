package defpackage;

import java.util.ArrayList;
public final class qcc implements Runnable {
    public final byte a;
    public final hdc b;
    public final long c;

    public qcc(hdc hdcVar, long j, byte b) {
        this.a = b;
        this.b = hdcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        hdc hdcVar = this.b;
        switch (b) {
            case 0:
                ru7.f(hdcVar.currentAccount).k(133, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) hdcVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        ca7 ca7Var = (ca7) arrayList.get(i);
                        if (ca7Var != null && ca7Var.k != null) {
                            arrayList2.add(hdcVar.getMessagesStorage().e0(ca7Var.f1(), ca7.B0(ca7Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    am.f3(new kx6(hdcVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

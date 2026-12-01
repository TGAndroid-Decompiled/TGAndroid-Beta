package defpackage;

import java.util.ArrayList;
public final class n9c implements Runnable {
    public final byte a;
    public final dac b;
    public final long c;

    public n9c(dac dacVar, long j, byte b) {
        this.a = b;
        this.b = dacVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        dac dacVar = this.b;
        switch (b) {
            case 0:
                nr7.f(dacVar.currentAccount).k(131, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) dacVar.n.S.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        a87 a87Var = (a87) arrayList.get(i);
                        if (a87Var != null && a87Var.k != null) {
                            arrayList2.add(dacVar.getMessagesStorage().e0(a87Var.e1(), a87.B0(a87Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    gl.d3(new hv6(dacVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}

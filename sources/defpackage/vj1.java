package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class vj1 {
    public final kq7 a;
    public final ConnectionsManager b;

    public vj1(int i) {
        this.a = kq7.w1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, qhe qheVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = this.a.n1(j);
        this.b.sendRequest(tLMethod, new sj1(qheVar, (byte) 0));
    }

    public final void b(long j, opc opcVar, qhe qheVar) {
        uj1 uj1Var = new uj1();
        kq7 kq7Var = this.a;
        kq7Var.C1(j);
        uj1Var.j = j;
        uj1Var.k = kq7Var.O0(Long.valueOf(-j));
        vo7 vo7Var = new vo7(uj1Var, opcVar, qheVar, (byte) 8);
        x0 x0Var = new x0(uj1Var, qheVar, (byte) 15);
        ConnectionsManager.getInstance(mfe.w0).sendRequest(new asc((byte) 25), new aq0((qhe) x0Var, kq7.w1(mfe.w0), (qhe) vo7Var, (byte) 1));
    }
}

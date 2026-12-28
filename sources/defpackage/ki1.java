package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class ki1 {
    public final gj7 a;
    public final ConnectionsManager b;

    public ki1(int i) {
        this.a = gj7.w1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, d8f d8fVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = this.a.n1(j);
        this.b.sendRequest(tLMethod, new hi1(d8fVar, (byte) 0));
    }

    public final void b(long j, ahd ahdVar, d8f d8fVar) {
        ji1 ji1Var = new ji1();
        gj7 gj7Var = this.a;
        gj7Var.C1(j);
        ji1Var.j = j;
        ji1Var.k = gj7Var.O0(Long.valueOf(-j));
        sh7 sh7Var = new sh7(ji1Var, ahdVar, d8fVar, (byte) 8);
        x0 x0Var = new x0(ji1Var, d8fVar, (byte) 15);
        ConnectionsManager.getInstance(b6f.w0).sendRequest(new wxd((byte) 6), new dp0((d8f) x0Var, gj7.w1(b6f.w0), (d8f) sh7Var, (byte) 1));
    }
}

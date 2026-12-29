package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class li1 {
    public final mk7 a;
    public final ConnectionsManager b;

    public li1(int i) {
        this.a = mk7.w1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, ubf ubfVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = this.a.n1(j);
        this.b.sendRequest(tLMethod, new ii1(ubfVar, (byte) 0));
    }

    public final void b(long j, ujd ujdVar, ubf ubfVar) {
        ki1 ki1Var = new ki1();
        mk7 mk7Var = this.a;
        mk7Var.C1(j);
        ki1Var.j = j;
        ki1Var.k = mk7Var.O0(Long.valueOf(-j));
        xi7 xi7Var = new xi7(ki1Var, ujdVar, ubfVar, (byte) 8);
        x0 x0Var = new x0(ki1Var, ubfVar, (byte) 15);
        ConnectionsManager.getInstance(t9f.w0).sendRequest(new r0e((byte) 6), new dp0((ubf) x0Var, mk7.w1(t9f.w0), (ubf) xi7Var, (byte) 1));
    }
}

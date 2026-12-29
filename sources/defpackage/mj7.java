package defpackage;

import org.telegram.tgnet.TLMethod;
public final class mj7 extends v81 {
    public final mk7 e;

    public mj7(mk7 mk7Var) {
        super(3600000);
        this.e = mk7Var;
    }

    @Override
    public final void e(int i, Object obj, nbf nbfVar) {
        Void r3 = (Void) obj;
        cn7.c0(i).a.b(new l23(i, nbfVar, (byte) 28));
    }

    @Override
    public final void f(int i, Object obj, long j, u81 u81Var) {
        Void r2 = (Void) obj;
        ?? tLMethod = new TLMethod();
        tLMethod.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new jz4(u81Var, (byte) 21));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Void r3 = (Void) obj;
        cn7.c0(i).a.b(new l23(i, (p7d) obj2, (byte) 29));
    }

    @Override
    public final boolean j(Object obj) {
        Void r1 = (Void) obj;
        return false;
    }
}

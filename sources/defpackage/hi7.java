package defpackage;

import org.telegram.tgnet.TLMethod;
public final class hi7 extends u81 {
    public final gj7 e;

    public hi7(gj7 gj7Var) {
        super(3600000);
        this.e = gj7Var;
    }

    @Override
    public final void e(int i, Object obj, w7f w7fVar) {
        Void r3 = (Void) obj;
        xl7.b0(i).a.b(new k23(i, w7fVar, (byte) 28));
    }

    @Override
    public final void f(int i, Object obj, long j, t81 t81Var) {
        Void r2 = (Void) obj;
        ?? tLMethod = new TLMethod();
        tLMethod.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new iz4(t81Var, (byte) 21));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Void r3 = (Void) obj;
        xl7.b0(i).a.b(new k23(i, (v4d) obj2, (byte) 29));
    }

    @Override
    public final boolean j(Object obj) {
        Void r1 = (Void) obj;
        return false;
    }
}

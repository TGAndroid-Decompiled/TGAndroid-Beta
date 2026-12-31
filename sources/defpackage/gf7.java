package defpackage;

import org.telegram.tgnet.TLMethod;
public final class gf7 extends j81 {
    public final gg7 e;

    public gf7(gg7 gg7Var) {
        super(3600000);
        this.e = gg7Var;
    }

    @Override
    public final void e(int i, Object obj, rjf rjfVar) {
        Void r3 = (Void) obj;
        wi7.c0(i).a.b(new w03(i, rjfVar, (byte) 28));
    }

    @Override
    public final void f(int i, Object obj, long j, i81 i81Var) {
        Void r2 = (Void) obj;
        ?? tLMethod = new TLMethod();
        tLMethod.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(tLMethod, new mc((byte) 0), new tw4(i81Var, (byte) 21));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Void r3 = (Void) obj;
        wi7.c0(i).a.b(new w03(i, (rfd) obj2, (byte) 29));
    }

    @Override
    public final boolean j(Object obj) {
        Void r1 = (Void) obj;
        return false;
    }
}

package defpackage;

import org.telegram.tgnet.TLMethod;
public final class df7 extends j81 {
    public final gg7 e;

    public df7(gg7 gg7Var) {
        this.e = gg7Var;
    }

    @Override
    public final void e(int i, Object obj, rjf rjfVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new bf7(i, (e) rjfVar, (byte) 0));
    }

    @Override
    public final void f(int i, Object obj, long j, i81 i81Var) {
        Integer num = (Integer) obj;
        ?? tLMethod = new TLMethod();
        tLMethod.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tLMethod, new cf7(i81Var, (byte) 0));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        wi7.c0(i).a.b(new w03(i, (ijd) obj2, (byte) 26));
    }

    @Override
    public final boolean j(Object obj) {
        Integer num = (Integer) obj;
        return false;
    }
}

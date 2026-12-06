package defpackage;

import org.telegram.tgnet.TLRPC;
public final class og7 extends f81 {
    public final qh7 e;

    public og7(qh7 qh7Var) {
        this.e = qh7Var;
    }

    @Override
    public final void e(int i, Object obj, fkc fkcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new mg7(i, (f) fkcVar, (byte) 0));
    }

    @Override
    public final void f(int i, Object obj, long j, e81 e81Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new ng7(e81Var, (byte) 0));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        gk7.a0(i).a.b(new kn3(i, (TLRPC.TL_help_appConfig) obj2, (byte) 26));
    }

    @Override
    public final boolean j(Object obj) {
        Integer num = (Integer) obj;
        return false;
    }
}

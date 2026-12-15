package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gi7 extends n81 {
    public final lj7 e;

    public gi7(lj7 lj7Var) {
        this.e = lj7Var;
    }

    @Override
    public final void e(int i, Object obj, qmc qmcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new ei7(i, (f) qmcVar, (byte) 0));
    }

    @Override
    public final void f(int i, Object obj, long j, m81 m81Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new fi7(m81Var, (byte) 0));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        zl7.a0(i).a.b(new f33(i, (TLRPC.TL_help_appConfig) obj2, (byte) 27));
    }

    @Override
    public final boolean j(Object obj) {
        Integer num = (Integer) obj;
        return false;
    }
}

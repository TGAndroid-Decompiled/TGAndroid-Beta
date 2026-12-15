package defpackage;

import org.telegram.tgnet.TLRPC;
public final class hi7 extends n81 {
    public final mj7 e;

    public hi7(mj7 mj7Var) {
        this.e = mj7Var;
    }

    @Override
    public final void e(int i, Object obj, smc smcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new fi7(i, (f) smcVar, (byte) 0));
    }

    @Override
    public final void f(int i, Object obj, long j, m81 m81Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new gi7(m81Var, (byte) 0));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        am7.a0(i).a.b(new f33(i, (TLRPC.TL_help_appConfig) obj2, (byte) 27));
    }

    @Override
    public final boolean j(Object obj) {
        Integer num = (Integer) obj;
        return false;
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class di7 extends n81 {
    public final ij7 e;

    public di7(ij7 ij7Var) {
        this.e = ij7Var;
    }

    @Override
    public final void e(int i, Object obj, jmc jmcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new bi7(i, (f) jmcVar, (byte) 0));
    }

    @Override
    public final void f(int i, Object obj, long j, m81 m81Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new ci7(m81Var, (byte) 0));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        wl7.a0(i).a.b(new f33(i, (TLRPC.TL_help_appConfig) obj2, (byte) 27));
    }

    @Override
    public final boolean j(Object obj) {
        Integer num = (Integer) obj;
        return false;
    }
}

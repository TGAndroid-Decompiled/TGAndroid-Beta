package defpackage;

import org.telegram.tgnet.TLRPC;
public final class uh7 extends k81 {
    public final xi7 e;

    public uh7(xi7 xi7Var) {
        this.e = xi7Var;
    }

    @Override
    public final void e(int i, Object obj, zkc zkcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new sh7(i, (f) zkcVar, (byte) 0));
    }

    @Override
    public final void f(int i, Object obj, long j, j81 j81Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new th7(j81Var, (byte) 0));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        ml7.a0(i).a.b(new v23(i, (TLRPC.TL_help_appConfig) obj2, (byte) 27));
    }

    @Override
    public final boolean j(Object obj) {
        Integer num = (Integer) obj;
        return false;
    }
}

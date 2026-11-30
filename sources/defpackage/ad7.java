package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ad7 extends c71 {
    public final ce7 e;

    public ad7(ce7 ce7Var) {
        this.e = ce7Var;
    }

    @Override
    public final void e(int i, Object obj, zec zecVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.c(new yc7(i, (f) zecVar, (byte) 0));
    }

    @Override
    public final void f(int i, Object obj, long j, b71 b71Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new zc7(b71Var, (byte) 0));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        rg7.a0(i).a.c(new rl3(i, (TLRPC.TL_help_appConfig) obj2, (byte) 25));
    }

    @Override
    public final boolean j(Object obj) {
        Integer num = (Integer) obj;
        return false;
    }
}

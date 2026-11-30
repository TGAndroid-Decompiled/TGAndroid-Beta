package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ce7 extends c71 {
    public final ef7 e;

    public ce7(ef7 ef7Var) {
        this.e = ef7Var;
    }

    @Override
    public final void e(int i, Object obj, ggc ggcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.c(new ae7(i, (f) ggcVar, (byte) 0));
    }

    @Override
    public final void f(int i, Object obj, long j, b71 b71Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new be7(b71Var, (byte) 0));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        uh7.a0(i).a.c(new tl3(i, (TLRPC.TL_help_appConfig) obj2, (byte) 25));
    }

    @Override
    public final boolean j(Object obj) {
        Integer num = (Integer) obj;
        return false;
    }
}

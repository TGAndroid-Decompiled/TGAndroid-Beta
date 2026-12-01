package defpackage;

import org.telegram.tgnet.TLRPC;
public final class df7 extends n71 {
    public final fg7 e;

    public df7(fg7 fg7Var) {
        this.e = fg7Var;
    }

    @Override
    public final void e(int i, Object obj, lhc lhcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.c(new bf7(i, (f) lhcVar, (byte) 0));
    }

    @Override
    public final void f(int i, Object obj, long j, m71 m71Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new cf7(m71Var, (byte) 0));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        vi7.a0(i).a.c(new lm3(i, (TLRPC.TL_help_appConfig) obj2, (byte) 25));
    }

    @Override
    public final boolean j(Object obj) {
        Integer num = (Integer) obj;
        return false;
    }
}

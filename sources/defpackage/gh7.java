package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gh7 extends k81 {
    public final li7 e;

    public gh7(li7 li7Var) {
        this.e = li7Var;
    }

    @Override
    public final void e(int i, Object obj, qkc qkcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new eh7(i, (f) qkcVar, (byte) 0));
    }

    @Override
    public final void f(int i, Object obj, long j, j81 j81Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new fh7(j81Var, (byte) 0));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        zk7.a0(i).a.b(new t23(i, (TLRPC.TL_help_appConfig) obj2, (byte) 27));
    }

    @Override
    public final boolean j(Object obj) {
        Integer num = (Integer) obj;
        return false;
    }
}

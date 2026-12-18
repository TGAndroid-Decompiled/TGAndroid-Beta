package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ao7 extends e91 {
    public final ep7 e;

    public ao7(ep7 ep7Var) {
        this.e = ep7Var;
    }

    @Override
    public final void e(int i, Object obj, rvc rvcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new yn7(i, (e) rvcVar, (byte) 0));
    }

    @Override
    public final void f(int i, Object obj, long j, d91 d91Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new zn7(d91Var, (byte) 0));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        sr7.a0(i).a.b(new k43(i, (TLRPC.TL_help_appConfig) obj2, (byte) 27));
    }

    @Override
    public final boolean j(Object obj) {
        Integer num = (Integer) obj;
        return false;
    }
}

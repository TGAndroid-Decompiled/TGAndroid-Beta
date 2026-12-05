package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ig7 extends a81 {
    public final kh7 e;

    public ig7(kh7 kh7Var) {
        this.e = kh7Var;
    }

    @Override
    public final void e(int i, Object obj, yjc yjcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new gg7(i, (f) yjcVar, (byte) 0));
    }

    @Override
    public final void f(int i, Object obj, long j, z71 z71Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new hg7(z71Var, (byte) 0));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        ak7.a0(i).a.b(new en3(i, (TLRPC.TL_help_appConfig) obj2, (byte) 26));
    }

    @Override
    public final boolean j(Object obj) {
        Integer num = (Integer) obj;
        return false;
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_getAppConfig;
public final class mp7 extends fa1 {
    public final pq7 e;

    public mp7(pq7 pq7Var) {
        this.e = pq7Var;
    }

    @Override
    public final void e(int i, Object obj, dyc dycVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new kp7(i, (e) dycVar, (byte) 0));
    }

    @Override
    public final void f(int i, Object obj, long j, ea1 ea1Var) {
        Integer num = (Integer) obj;
        TLMethod_help_getAppConfig tLMethod_help_getAppConfig = new TLMethod_help_getAppConfig();
        tLMethod_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tLMethod_help_getAppConfig, new lp7(ea1Var, (byte) 0));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        et7.a0(i).a.b(new n53(i, (TLRPC.TL_help_appConfig) obj2, (byte) 26));
    }

    @Override
    public final boolean j(Object obj) {
        Integer num = (Integer) obj;
        return false;
    }
}

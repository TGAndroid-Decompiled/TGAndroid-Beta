package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_getAppConfig;
public final class mj7 extends k81 {
    public final pk7 e;

    public mj7(pk7 pk7Var) {
        this.e = pk7Var;
    }

    @Override
    public final void e(int i, Object obj, vpc vpcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new kj7(i, (f) vpcVar, (byte) 0));
    }

    @Override
    public final void f(int i, Object obj, long j, j81 j81Var) {
        Integer num = (Integer) obj;
        TLMethod_help_getAppConfig tLMethod_help_getAppConfig = new TLMethod_help_getAppConfig();
        tLMethod_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tLMethod_help_getAppConfig, new lj7(j81Var, (byte) 0));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        en7.a0(i).a.b(new d33(i, (TLRPC.TL_help_appConfig) obj2, (byte) 26));
    }

    @Override
    public final boolean j(Object obj) {
        Integer num = (Integer) obj;
        return false;
    }
}

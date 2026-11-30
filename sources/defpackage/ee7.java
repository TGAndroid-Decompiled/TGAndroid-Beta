package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
public final class ee7 extends c71 {
    public final ef7 e;

    public ee7(ef7 ef7Var) {
        this.e = ef7Var;
    }

    @Override
    public final boolean b(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }

    @Override
    public final void e(int i, Object obj, ggc ggcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.c(new ae7(i, (f) ggcVar, (byte) 1));
    }

    @Override
    public final void f(int i, Object obj, long j, b71 b71Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new be7(b71Var, (byte) 1));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        uh7.a0(i).a.c(new tl3(i, (TLRPC.messages_AvailableEffects) obj2, (byte) 26));
    }

    @Override
    public final void h(int i, long j) {
        SharedPreferences.Editor edit = this.e.Y3.edit();
        edit.putLong("effects_last_" + i, j).apply();
    }
}

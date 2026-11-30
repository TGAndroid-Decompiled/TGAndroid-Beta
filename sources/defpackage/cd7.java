package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
public final class cd7 extends c71 {
    public final ce7 e;

    public cd7(ce7 ce7Var) {
        this.e = ce7Var;
    }

    @Override
    public final boolean b(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }

    @Override
    public final void e(int i, Object obj, zec zecVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.c(new yc7(i, (f) zecVar, (byte) 1));
    }

    @Override
    public final void f(int i, Object obj, long j, b71 b71Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new zc7(b71Var, (byte) 1));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        rg7.a0(i).a.c(new rl3(i, (TLRPC.messages_AvailableEffects) obj2, (byte) 26));
    }

    @Override
    public final void h(int i, long j) {
        SharedPreferences.Editor edit = this.e.Y3.edit();
        edit.putLong("effects_last_" + i, j).apply();
    }
}

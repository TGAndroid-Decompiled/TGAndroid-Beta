package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
public final class co7 extends e91 {
    public final ep7 e;

    public co7(ep7 ep7Var) {
        this.e = ep7Var;
    }

    @Override
    public final boolean b(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }

    @Override
    public final void e(int i, Object obj, rvc rvcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new yn7(i, (e) rvcVar, (byte) 1));
    }

    @Override
    public final void f(int i, Object obj, long j, d91 d91Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new zn7(d91Var, (byte) 1));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        sr7.a0(i).a.b(new k43(i, (TLRPC.messages_AvailableEffects) obj2, (byte) 28));
    }

    @Override
    public final void h(int i, long j) {
        SharedPreferences.Editor edit = this.e.d4.edit();
        edit.putLong("effects_last_" + i, j).apply();
    }
}

package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
public final class fi7 extends n81 {
    public final ij7 e;

    public fi7(ij7 ij7Var) {
        this.e = ij7Var;
    }

    @Override
    public final boolean b(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }

    @Override
    public final void e(int i, Object obj, jmc jmcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new bi7(i, (f) jmcVar, (byte) 1));
    }

    @Override
    public final void f(int i, Object obj, long j, m81 m81Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new ci7(m81Var, (byte) 1));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        wl7.a0(i).a.b(new f33(i, (TLRPC.messages_AvailableEffects) obj2, (byte) 28));
    }

    @Override
    public final void h(int i, long j) {
        SharedPreferences.Editor edit = this.e.a4.edit();
        edit.putLong("effects_last_" + i, j).apply();
    }
}

package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
public final class qg7 extends f81 {
    public final qh7 e;

    public qg7(qh7 qh7Var) {
        this.e = qh7Var;
    }

    @Override
    public final boolean b(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }

    @Override
    public final void e(int i, Object obj, fkc fkcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new mg7(i, (f) fkcVar, (byte) 1));
    }

    @Override
    public final void f(int i, Object obj, long j, e81 e81Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new ng7(e81Var, (byte) 1));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        gk7.a0(i).a.b(new kn3(i, (TLRPC.messages_AvailableEffects) obj2, (byte) 27));
    }

    @Override
    public final void h(int i, long j) {
        SharedPreferences.Editor edit = this.e.a4.edit();
        edit.putLong("effects_last_" + i, j).apply();
    }
}

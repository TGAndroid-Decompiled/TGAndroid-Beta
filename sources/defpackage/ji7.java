package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
public final class ji7 extends n81 {
    public final mj7 e;

    public ji7(mj7 mj7Var) {
        this.e = mj7Var;
    }

    @Override
    public final boolean b(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }

    @Override
    public final void e(int i, Object obj, smc smcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new fi7(i, (f) smcVar, (byte) 1));
    }

    @Override
    public final void f(int i, Object obj, long j, m81 m81Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new gi7(m81Var, (byte) 1));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        am7.a0(i).a.b(new f33(i, (TLRPC.messages_AvailableEffects) obj2, (byte) 28));
    }

    @Override
    public final void h(int i, long j) {
        SharedPreferences.Editor edit = this.e.a4.edit();
        edit.putLong("effects_last_" + i, j).apply();
    }
}

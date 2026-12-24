package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getAvailableEffects;
public final class op7 extends fa1 {
    public final pq7 e;

    public op7(pq7 pq7Var) {
        this.e = pq7Var;
    }

    @Override
    public final boolean b(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }

    @Override
    public final void e(int i, Object obj, dyc dycVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new kp7(i, (e) dycVar, (byte) 1));
    }

    @Override
    public final void f(int i, Object obj, long j, ea1 ea1Var) {
        Integer num = (Integer) obj;
        TLMethod_messages_getAvailableEffects tLMethod_messages_getAvailableEffects = new TLMethod_messages_getAvailableEffects();
        tLMethod_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tLMethod_messages_getAvailableEffects, new lp7(ea1Var, (byte) 1));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        et7.a0(i).a.b(new n53(i, (TLRPC.messages_AvailableEffects) obj2, (byte) 27));
    }

    @Override
    public final void h(int i, long j) {
        SharedPreferences.Editor edit = this.e.d4.edit();
        edit.putLong("effects_last_" + i, j).apply();
    }
}

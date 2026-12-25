package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getAvailableEffects;
public final class bp7 extends da1 {
    public final cq7 e;

    public bp7(cq7 cq7Var) {
        this.e = cq7Var;
    }

    @Override
    public final boolean b(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }

    @Override
    public final void e(int i, Object obj, vwc vwcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new xo7(i, (e) vwcVar, (byte) 1));
    }

    @Override
    public final void f(int i, Object obj, long j, ca1 ca1Var) {
        Integer num = (Integer) obj;
        TLMethod_messages_getAvailableEffects tLMethod_messages_getAvailableEffects = new TLMethod_messages_getAvailableEffects();
        tLMethod_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tLMethod_messages_getAvailableEffects, new yo7(ca1Var, (byte) 1));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        qs7.a0(i).a.b(new l53(i, (TLRPC.messages_AvailableEffects) obj2, (byte) 27));
    }

    @Override
    public final void h(int i, long j) {
        SharedPreferences.Editor edit = this.e.d4.edit();
        edit.putLong("effects_last_" + i, j).apply();
    }
}

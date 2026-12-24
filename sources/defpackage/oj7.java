package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getAvailableEffects;
public final class oj7 extends k81 {
    public final pk7 e;

    public oj7(pk7 pk7Var) {
        this.e = pk7Var;
    }

    @Override
    public final boolean b(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }

    @Override
    public final void e(int i, Object obj, vpc vpcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new kj7(i, (f) vpcVar, (byte) 1));
    }

    @Override
    public final void f(int i, Object obj, long j, j81 j81Var) {
        Integer num = (Integer) obj;
        TLMethod_messages_getAvailableEffects tLMethod_messages_getAvailableEffects = new TLMethod_messages_getAvailableEffects();
        tLMethod_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tLMethod_messages_getAvailableEffects, new lj7(j81Var, (byte) 1));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        en7.a0(i).a.b(new d33(i, (TLRPC.messages_AvailableEffects) obj2, (byte) 27));
    }

    @Override
    public final void h(int i, long j) {
        SharedPreferences.Editor edit = this.e.a4.edit();
        edit.putLong("effects_last_" + i, j).apply();
    }
}

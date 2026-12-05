package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
public final class kg7 extends a81 {
    public final kh7 e;

    public kg7(kh7 kh7Var) {
        this.e = kh7Var;
    }

    @Override
    public final boolean b(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }

    @Override
    public final void e(int i, Object obj, yjc yjcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new gg7(i, (f) yjcVar, (byte) 1));
    }

    @Override
    public final void f(int i, Object obj, long j, z71 z71Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new hg7(z71Var, (byte) 1));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        ak7.a0(i).a.b(new en3(i, (TLRPC.messages_AvailableEffects) obj2, (byte) 27));
    }

    @Override
    public final void h(int i, long j) {
        SharedPreferences.Editor edit = this.e.a4.edit();
        edit.putLong("effects_last_" + i, j).apply();
    }
}

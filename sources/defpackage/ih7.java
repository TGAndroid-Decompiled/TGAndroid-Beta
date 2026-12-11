package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
public final class ih7 extends k81 {
    public final li7 e;

    public ih7(li7 li7Var) {
        this.e = li7Var;
    }

    @Override
    public final boolean b(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }

    @Override
    public final void e(int i, Object obj, qkc qkcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new eh7(i, (f) qkcVar, (byte) 1));
    }

    @Override
    public final void f(int i, Object obj, long j, j81 j81Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new fh7(j81Var, (byte) 1));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        zk7.a0(i).a.b(new t23(i, (TLRPC.messages_AvailableEffects) obj2, (byte) 28));
    }

    @Override
    public final void h(int i, long j) {
        SharedPreferences.Editor edit = this.e.a4.edit();
        edit.putLong("effects_last_" + i, j).apply();
    }
}

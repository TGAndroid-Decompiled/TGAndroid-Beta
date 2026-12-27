package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class jp7 extends z91 {
    public final kq7 e;

    public jp7(kq7 kq7Var) {
        this.e = kq7Var;
    }

    @Override
    public final boolean b(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }

    @Override
    public final void e(int i, Object obj, jhe jheVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new fp7(i, (e) jheVar, (byte) 1));
    }

    @Override
    public final void f(int i, Object obj, long j, y91 y91Var) {
        Integer num = (Integer) obj;
        ?? tLMethod = new TLMethod();
        tLMethod.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tLMethod, new gp7(y91Var, (byte) 1));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        at7.b0(i).a.b(new f53(i, (TLRPC.messages_AvailableEffects) obj2, (byte) 27));
    }

    @Override
    public final void h(int i, long j) {
        SharedPreferences.Editor edit = this.e.d4.edit();
        edit.putLong("effects_last_" + i, j).apply();
    }
}

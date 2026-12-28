package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLMethod;
public final class gi7 extends u81 {
    public final gj7 e;

    public gi7(gj7 gj7Var) {
        this.e = gj7Var;
    }

    @Override
    public final boolean b(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }

    @Override
    public final void e(int i, Object obj, w7f w7fVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new ci7(i, (e) w7fVar, (byte) 1));
    }

    @Override
    public final void f(int i, Object obj, long j, t81 t81Var) {
        Integer num = (Integer) obj;
        ?? tLMethod = new TLMethod();
        tLMethod.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tLMethod, new di7(t81Var, (byte) 1));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        xl7.b0(i).a.b(new k23(i, (cad) obj2, (byte) 27));
    }

    @Override
    public final void h(int i, long j) {
        SharedPreferences.Editor edit = this.e.d4.edit();
        edit.putLong("effects_last_" + i, j).apply();
    }
}

package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLMethod;
public final class lj7 extends v81 {
    public final mk7 e;

    public lj7(mk7 mk7Var) {
        this.e = mk7Var;
    }

    @Override
    public final boolean b(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }

    @Override
    public final void e(int i, Object obj, nbf nbfVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new hj7(i, (e) nbfVar, (byte) 1));
    }

    @Override
    public final void f(int i, Object obj, long j, u81 u81Var) {
        Integer num = (Integer) obj;
        ?? tLMethod = new TLMethod();
        tLMethod.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tLMethod, new ij7(u81Var, (byte) 1));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        cn7.c0(i).a.b(new l23(i, (wcd) obj2, (byte) 27));
    }

    @Override
    public final void h(int i, long j) {
        SharedPreferences.Editor edit = this.e.d4.edit();
        edit.putLong("effects_last_" + i, j).apply();
    }
}

package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
public final class ff7 extends n71 {
    public final fg7 e;

    public ff7(fg7 fg7Var) {
        this.e = fg7Var;
    }

    @Override
    public final boolean b(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }

    @Override
    public final void e(int i, Object obj, ohc ohcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.c(new bf7(i, (f) ohcVar, (byte) 1));
    }

    @Override
    public final void f(int i, Object obj, long j, m71 m71Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new cf7(m71Var, (byte) 1));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        vi7.a0(i).a.c(new lm3(i, (TLRPC.messages_AvailableEffects) obj2, (byte) 26));
    }

    @Override
    public final void h(int i, long j) {
        SharedPreferences.Editor edit = this.e.Y3.edit();
        edit.putLong("effects_last_" + i, j).apply();
    }
}

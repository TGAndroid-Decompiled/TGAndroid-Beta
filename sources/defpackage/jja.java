package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class jja implements qe5 {
    public final zla a;

    public jja(zla zlaVar) {
        this.a = zlaVar;
    }

    @Override
    public final void a(re5 re5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        re5Var.presentFragment(new zv1(bundle), true);
        nka nkaVar = this.a.S;
        e eVar = nkaVar.r.y1;
        if (nkaVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(nkaVar.n, true);
            nkaVar.n = 0;
        }
        nkaVar.d.clear();
        nkaVar.e = false;
        nkaVar.h = false;
        nkaVar.E(0L);
        TLRPC.User Y1 = eVar.getMessagesController().Y1(Long.valueOf(nkaVar.F()));
        if (Y1 != null) {
            eVar.getMessagesController().g3(Y1, eVar.getClassGuid(), true, null);
        }
    }
}

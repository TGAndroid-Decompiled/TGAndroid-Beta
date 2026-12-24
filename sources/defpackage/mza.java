package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class mza implements ip5 {
    public final a2b a;

    public mza(a2b a2bVar) {
        this.a = a2bVar;
    }

    @Override
    public final void a(jp5 jp5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        jp5Var.presentFragment(new yx1(bundle), true);
        p0b p0bVar = this.a.I;
        e eVar = p0bVar.r.k1;
        if (p0bVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(p0bVar.n, true);
            p0bVar.n = 0;
        }
        p0bVar.d.clear();
        p0bVar.e = false;
        p0bVar.h = false;
        p0bVar.E(0L);
        TLRPC.User a2 = eVar.getMessagesController().a2(Long.valueOf(p0bVar.F()));
        if (a2 != null) {
            eVar.getMessagesController().j3(a2, eVar.getClassGuid(), true, null);
        }
    }
}

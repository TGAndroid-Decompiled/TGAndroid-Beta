package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class dza implements zo5 {
    public final s1b a;

    public dza(s1b s1bVar) {
        this.a = s1bVar;
    }

    @Override
    public final void a(ap5 ap5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        ap5Var.presentFragment(new rx1(bundle), true);
        h0b h0bVar = this.a.I;
        e eVar = h0bVar.r.k1;
        if (h0bVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(h0bVar.n, true);
            h0bVar.n = 0;
        }
        h0bVar.d.clear();
        h0bVar.e = false;
        h0bVar.h = false;
        h0bVar.E(0L);
        TLRPC.User b2 = eVar.getMessagesController().b2(Long.valueOf(h0bVar.F()));
        if (b2 != null) {
            eVar.getMessagesController().k3(b2, eVar.getClassGuid(), true, null);
        }
    }
}

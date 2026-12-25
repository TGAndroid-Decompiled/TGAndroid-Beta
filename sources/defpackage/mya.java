package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class mya implements ep5 {
    public final a1b a;

    public mya(a1b a1bVar) {
        this.a = a1bVar;
    }

    @Override
    public final void a(fp5 fp5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        fp5Var.presentFragment(new wx1(bundle), true);
        pza pzaVar = this.a.I;
        e eVar = pzaVar.r.k1;
        if (pzaVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(pzaVar.n, true);
            pzaVar.n = 0;
        }
        pzaVar.d.clear();
        pzaVar.e = false;
        pzaVar.h = false;
        pzaVar.E(0L);
        TLRPC.User b2 = eVar.getMessagesController().b2(Long.valueOf(pzaVar.F()));
        if (b2 != null) {
            eVar.getMessagesController().k3(b2, eVar.getClassGuid(), true, null);
        }
    }
}

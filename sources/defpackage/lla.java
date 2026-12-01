package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lla implements wf5 {
    public final coa a;

    public lla(coa coaVar) {
        this.a = coaVar;
    }

    @Override
    public final void a(xf5 xf5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        xf5Var.presentFragment(new ov1(bundle), true);
        pma pmaVar = this.a.S;
        e eVar = pmaVar.r.y1;
        if (pmaVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(pmaVar.n, true);
            pmaVar.n = 0;
        }
        pmaVar.d.clear();
        pmaVar.e = false;
        pmaVar.h = false;
        pmaVar.E(0L);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(pmaVar.F()));
        if (X1 != null) {
            eVar.getMessagesController().f3(X1, eVar.getClassGuid(), true, null);
        }
    }
}

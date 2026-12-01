package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ola implements wf5 {
    public final foa a;

    public ola(foa foaVar) {
        this.a = foaVar;
    }

    @Override
    public final void a(xf5 xf5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        xf5Var.presentFragment(new ov1(bundle), true);
        sma smaVar = this.a.S;
        e eVar = smaVar.r.y1;
        if (smaVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(smaVar.n, true);
            smaVar.n = 0;
        }
        smaVar.d.clear();
        smaVar.e = false;
        smaVar.h = false;
        smaVar.E(0L);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(smaVar.F()));
        if (X1 != null) {
            eVar.getMessagesController().f3(X1, eVar.getClassGuid(), true, null);
        }
    }
}

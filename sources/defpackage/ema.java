package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ema implements sg5 {
    public final uoa a;

    public ema(uoa uoaVar) {
        this.a = uoaVar;
    }

    @Override
    public final void a(tg5 tg5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        tg5Var.presentFragment(new cw1(bundle), true);
        ina inaVar = this.a.S;
        e eVar = inaVar.r.y1;
        if (inaVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(inaVar.n, true);
            inaVar.n = 0;
        }
        inaVar.d.clear();
        inaVar.e = false;
        inaVar.h = false;
        inaVar.E(0L);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(inaVar.F()));
        if (X1 != null) {
            eVar.getMessagesController().f3(X1, eVar.getClassGuid(), true, null);
        }
    }
}

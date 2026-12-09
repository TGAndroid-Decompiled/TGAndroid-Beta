package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class toa implements ji5 {
    public final kra a;

    public toa(kra kraVar) {
        this.a = kraVar;
    }

    @Override
    public final void a(ki5 ki5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        ki5Var.presentFragment(new kw1(bundle), true);
        xpa xpaVar = this.a.S;
        e eVar = xpaVar.r.y1;
        if (xpaVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(xpaVar.n, true);
            xpaVar.n = 0;
        }
        xpaVar.d.clear();
        xpaVar.e = false;
        xpaVar.h = false;
        xpaVar.E(0L);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(xpaVar.F()));
        if (X1 != null) {
            eVar.getMessagesController().f3(X1, eVar.getClassGuid(), true, null);
        }
    }
}

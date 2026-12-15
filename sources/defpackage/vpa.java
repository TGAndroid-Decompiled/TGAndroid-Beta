package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vpa implements dj5 {
    public final nsa a;

    public vpa(nsa nsaVar) {
        this.a = nsaVar;
    }

    @Override
    public final void a(ej5 ej5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        ej5Var.presentFragment(new gw1(bundle), true);
        zqa zqaVar = this.a.S;
        e eVar = zqaVar.r.y1;
        if (zqaVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(zqaVar.n, true);
            zqaVar.n = 0;
        }
        zqaVar.d.clear();
        zqaVar.e = false;
        zqaVar.h = false;
        zqaVar.E(0L);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(zqaVar.F()));
        if (X1 != null) {
            eVar.getMessagesController().f3(X1, eVar.getClassGuid(), true, null);
        }
    }
}

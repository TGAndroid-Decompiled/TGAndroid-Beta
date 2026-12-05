package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class mna implements zg5 {
    public final bqa a;

    public mna(bqa bqaVar) {
        this.a = bqaVar;
    }

    @Override
    public final void a(ah5 ah5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        ah5Var.presentFragment(new bw1(bundle), true);
        qoa qoaVar = this.a.S;
        e eVar = qoaVar.r.y1;
        if (qoaVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(qoaVar.n, true);
            qoaVar.n = 0;
        }
        qoaVar.d.clear();
        qoaVar.e = false;
        qoaVar.h = false;
        qoaVar.E(0L);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(qoaVar.F()));
        if (X1 != null) {
            eVar.getMessagesController().f3(X1, eVar.getClassGuid(), true, null);
        }
    }
}

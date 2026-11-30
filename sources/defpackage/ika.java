package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ika implements ye5 {
    public final yma a;

    public ika(yma ymaVar) {
        this.a = ymaVar;
    }

    @Override
    public final void a(ze5 ze5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        ze5Var.presentFragment(new cv1(bundle), true);
        mla mlaVar = this.a.S;
        e eVar = mlaVar.r.y1;
        if (mlaVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(mlaVar.n, true);
            mlaVar.n = 0;
        }
        mlaVar.d.clear();
        mlaVar.e = false;
        mlaVar.h = false;
        mlaVar.E(0L);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(mlaVar.F()));
        if (X1 != null) {
            eVar.getMessagesController().f3(X1, eVar.getClassGuid(), true, null);
        }
    }
}

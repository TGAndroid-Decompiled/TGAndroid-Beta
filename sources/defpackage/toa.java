package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class toa implements mj5, vpa {
    public final uqa a;

    public toa(uqa uqaVar) {
        this.a = uqaVar;
    }

    @Override
    public final a8 N0(int i, Runnable runnable, String str, boolean z, boolean z2) {
        uqa uqaVar = this.a;
        a8 e = uqaVar.h.e(0, i, str);
        if (z) {
            int i2 = aje.j7;
            e.d(uqaVar.e0(i2), uqaVar.e0(i2));
        }
        e.setOnClickListener(new dy2(this, z2, runnable));
        return e;
    }

    @Override
    public final void U() {
        this.a.h.a(-1);
    }

    @Override
    public final void d(nj5 nj5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        nj5Var.presentFragment(new yv1(bundle), true);
        lpa lpaVar = this.a.I;
        e eVar = lpaVar.r.k1;
        if (lpaVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(lpaVar.n, true);
            lpaVar.n = 0;
        }
        lpaVar.d.clear();
        lpaVar.e = false;
        lpaVar.h = false;
        lpaVar.E(0L);
        qzc b2 = eVar.getMessagesController().b2(Long.valueOf(lpaVar.F()));
        if (b2 != null) {
            eVar.getMessagesController().k3(b2, eVar.getClassGuid(), true, null);
        }
    }

    @Override
    public final a8 q0(String str) {
        tta ttaVar = this.a.h;
        return ttaVar.d(0, 0, null, str, true, true, ttaVar.q0);
    }
}

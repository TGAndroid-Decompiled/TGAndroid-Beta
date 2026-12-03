package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
public final class pbc extends m1a {
    public final acc f;

    public pbc(acc accVar, Context context, rtb rtbVar) {
        super(context, 14.0f, rtbVar);
        this.f = accVar;
    }

    @Override
    public final void a(String str) {
        tab tabVar = this.f.w;
        sab sabVar = tabVar.T;
        int i = tabVar.c;
        if (tabVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(tabVar.O, true);
            tabVar.O = 0;
        }
        if (tabVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(tabVar.P, true);
            tabVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            tabVar.S = null;
            tabVar.G.clear();
            tabVar.J.clear();
            tabVar.F.clear();
            tabVar.e.b(false);
            tabVar.f();
        } else {
            tabVar.S = str.toLowerCase();
        }
        ol.r(sabVar);
        ol.e3(sabVar, 300L);
    }
}

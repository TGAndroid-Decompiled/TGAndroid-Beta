package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
public final class sfc extends w4a {
    public final dgc f;

    public sfc(dgc dgcVar, Context context, rxb rxbVar) {
        super(context, 14.0f, rxbVar);
        this.f = dgcVar;
    }

    @Override
    public final void a(String str) {
        teb tebVar = this.f.w;
        seb sebVar = tebVar.T;
        int i = tebVar.c;
        if (tebVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(tebVar.O, true);
            tebVar.O = 0;
        }
        if (tebVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(tebVar.P, true);
            tebVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            tebVar.S = null;
            tebVar.G.clear();
            tebVar.J.clear();
            tebVar.F.clear();
            tebVar.e.b(false);
            tebVar.f();
        } else {
            tebVar.S = str.toLowerCase();
        }
        bm.r(sebVar);
        bm.g3(sebVar, 300L);
    }
}

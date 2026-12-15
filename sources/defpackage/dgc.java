package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
public final class dgc extends c5a {
    public final ogc f;

    public dgc(ogc ogcVar, Context context, cyb cybVar) {
        super(context, 14.0f, cybVar);
        this.f = ogcVar;
    }

    @Override
    public final void a(String str) {
        afb afbVar = this.f.w;
        zeb zebVar = afbVar.T;
        int i = afbVar.c;
        if (afbVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(afbVar.O, true);
            afbVar.O = 0;
        }
        if (afbVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(afbVar.P, true);
            afbVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            afbVar.S = null;
            afbVar.G.clear();
            afbVar.J.clear();
            afbVar.F.clear();
            afbVar.e.b(false);
            afbVar.f();
        } else {
            afbVar.S = str.toLowerCase();
        }
        bm.r(zebVar);
        bm.g3(zebVar, 300L);
    }
}

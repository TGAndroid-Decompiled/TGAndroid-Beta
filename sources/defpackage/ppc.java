package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
public final class ppc extends ida {
    public final aqc f;

    public ppc(aqc aqcVar, Context context, z6c z6cVar) {
        super(context, 14.0f, z6cVar);
        this.f = aqcVar;
    }

    @Override
    public final void a(String str) {
        qnb qnbVar = this.f.w;
        pnb pnbVar = qnbVar.W;
        int i = qnbVar.c;
        if (qnbVar.R != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(qnbVar.R, true);
            qnbVar.R = 0;
        }
        if (qnbVar.S != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(qnbVar.S, true);
            qnbVar.S = 0;
        }
        if (TextUtils.isEmpty(str)) {
            qnbVar.V = null;
            qnbVar.J.clear();
            qnbVar.M.clear();
            qnbVar.I.clear();
            qnbVar.e.b(false);
            qnbVar.f();
        } else {
            qnbVar.V = str.toLowerCase();
        }
        cn.r(pnbVar);
        cn.h3(pnbVar, 300L);
    }
}

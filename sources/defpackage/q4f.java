package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
public final class q4f extends b6a {
    public final y4f f;

    public q4f(y4f y4fVar, Context context, ule uleVar) {
        super(context, 14.0f, uleVar);
        this.f = y4fVar;
    }

    @Override
    public final void a(String str) {
        seb sebVar = this.f.w;
        reb rebVar = sebVar.W;
        int i = sebVar.c;
        if (sebVar.R != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(sebVar.R, true);
            sebVar.R = 0;
        }
        if (sebVar.S != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(sebVar.S, true);
            sebVar.S = 0;
        }
        if (TextUtils.isEmpty(str)) {
            sebVar.V = null;
            sebVar.J.clear();
            sebVar.M.clear();
            sebVar.I.clear();
            sebVar.e.r(false);
            sebVar.f();
        } else {
            sebVar.V = str.toLowerCase();
        }
        nm.r(rebVar);
        nm.i3(rebVar, 300L);
    }
}

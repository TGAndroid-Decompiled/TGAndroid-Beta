package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
public final class s8c extends uy9 {
    public final e9c f;

    public s8c(e9c e9cVar, Context context, wqb wqbVar) {
        super(context, 14.0f, wqbVar);
        this.f = e9cVar;
    }

    @Override
    public final void a(String str) {
        w7b w7bVar = this.f.w;
        v7b v7bVar = w7bVar.T;
        int i = w7bVar.c;
        if (w7bVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(w7bVar.O, true);
            w7bVar.O = 0;
        }
        if (w7bVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(w7bVar.P, true);
            w7bVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            w7bVar.S = null;
            w7bVar.G.clear();
            w7bVar.J.clear();
            w7bVar.F.clear();
            w7bVar.e.b(false);
            w7bVar.f();
        } else {
            w7bVar.S = str.toLowerCase();
        }
        hm.r(v7bVar);
        hm.d3(v7bVar, 300L);
    }
}

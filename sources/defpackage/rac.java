package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
public final class rac extends t0a {
    public final cbc f;

    public rac(cbc cbcVar, Context context, vsb vsbVar) {
        super(context, 14.0f, vsbVar);
        this.f = cbcVar;
    }

    @Override
    public final void a(String str) {
        x9b x9bVar = this.f.w;
        w9b w9bVar = x9bVar.T;
        int i = x9bVar.c;
        if (x9bVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(x9bVar.O, true);
            x9bVar.O = 0;
        }
        if (x9bVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(x9bVar.P, true);
            x9bVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            x9bVar.S = null;
            x9bVar.G.clear();
            x9bVar.J.clear();
            x9bVar.F.clear();
            x9bVar.e.b(false);
            x9bVar.f();
        } else {
            x9bVar.S = str.toLowerCase();
        }
        gl.r(w9bVar);
        gl.e3(w9bVar, 300L);
    }
}

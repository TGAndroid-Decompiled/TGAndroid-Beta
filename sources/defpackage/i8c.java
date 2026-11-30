package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
public final class i8c extends my9 {
    public final t8c f;

    public i8c(t8c t8cVar, Context context, kqb kqbVar) {
        super(context, 14.0f, kqbVar);
        this.f = t8cVar;
    }

    @Override
    public final void a(String str) {
        p7b p7bVar = this.f.w;
        o7b o7bVar = p7bVar.T;
        int i = p7bVar.c;
        if (p7bVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(p7bVar.O, true);
            p7bVar.O = 0;
        }
        if (p7bVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(p7bVar.P, true);
            p7bVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            p7bVar.S = null;
            p7bVar.G.clear();
            p7bVar.J.clear();
            p7bVar.F.clear();
            p7bVar.e.b(false);
            p7bVar.f();
        } else {
            p7bVar.S = str.toLowerCase();
        }
        gl.r(o7bVar);
        gl.e3(o7bVar, 300L);
    }
}

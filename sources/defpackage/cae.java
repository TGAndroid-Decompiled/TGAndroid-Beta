package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
public final class cae extends aea {
    public final nae f;

    public cae(nae naeVar, Context context, krd krdVar) {
        super(context, 14.0f, krdVar);
        this.f = naeVar;
    }

    @Override
    public final void a(String str) {
        iob iobVar = this.f.w;
        hob hobVar = iobVar.W;
        int i = iobVar.c;
        if (iobVar.R != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(iobVar.R, true);
            iobVar.R = 0;
        }
        if (iobVar.S != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(iobVar.S, true);
            iobVar.S = 0;
        }
        if (TextUtils.isEmpty(str)) {
            iobVar.V = null;
            iobVar.J.clear();
            iobVar.M.clear();
            iobVar.I.clear();
            iobVar.e.b(false);
            iobVar.f();
        } else {
            iobVar.V = str.toLowerCase();
        }
        an.r(hobVar);
        an.i3(hobVar, 300L);
    }
}

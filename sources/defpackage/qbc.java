package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
public final class qbc extends n1a {
    public final bcc f;

    public qbc(bcc bccVar, Context context, stb stbVar) {
        super(context, 14.0f, stbVar);
        this.f = bccVar;
    }

    @Override
    public final void a(String str) {
        uab uabVar = this.f.w;
        tab tabVar = uabVar.T;
        int i = uabVar.c;
        if (uabVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(uabVar.O, true);
            uabVar.O = 0;
        }
        if (uabVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(uabVar.P, true);
            uabVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            uabVar.S = null;
            uabVar.G.clear();
            uabVar.J.clear();
            uabVar.F.clear();
            uabVar.e.b(false);
            uabVar.f();
        } else {
            uabVar.S = str.toLowerCase();
        }
        pl.r(tabVar);
        pl.f3(tabVar, 300L);
    }
}

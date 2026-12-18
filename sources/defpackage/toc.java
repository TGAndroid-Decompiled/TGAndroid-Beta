package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
public final class toc extends tca {
    public final epc f;

    public toc(epc epcVar, Context context, f6c f6cVar) {
        super(context, 14.0f, f6cVar);
        this.f = epcVar;
    }

    @Override
    public final void a(String str) {
        smb smbVar = this.f.w;
        rmb rmbVar = smbVar.W;
        int i = smbVar.c;
        if (smbVar.R != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(smbVar.R, true);
            smbVar.R = 0;
        }
        if (smbVar.S != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(smbVar.S, true);
            smbVar.S = 0;
        }
        if (TextUtils.isEmpty(str)) {
            smbVar.V = null;
            smbVar.J.clear();
            smbVar.M.clear();
            smbVar.I.clear();
            smbVar.e.b(false);
            smbVar.f();
        } else {
            smbVar.V = str.toLowerCase();
        }
        cm.r(rmbVar);
        cm.g3(rmbVar, 300L);
    }
}

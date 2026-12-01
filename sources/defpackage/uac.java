package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
public final class uac extends v0a {
    public final fbc f;

    public uac(fbc fbcVar, Context context, ysb ysbVar) {
        super(context, 14.0f, ysbVar);
        this.f = fbcVar;
    }

    @Override
    public final void a(String str) {
        aab aabVar = this.f.w;
        z9b z9bVar = aabVar.T;
        int i = aabVar.c;
        if (aabVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(aabVar.O, true);
            aabVar.O = 0;
        }
        if (aabVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(aabVar.P, true);
            aabVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            aabVar.S = null;
            aabVar.G.clear();
            aabVar.J.clear();
            aabVar.F.clear();
            aabVar.e.b(false);
            aabVar.f();
        } else {
            aabVar.S = str.toLowerCase();
        }
        gl.r(z9bVar);
        gl.e3(z9bVar, 300L);
    }
}

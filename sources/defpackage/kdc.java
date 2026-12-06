package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
public final class kdc extends e3a {
    public final vdc f;

    public kdc(vdc vdcVar, Context context, nvb nvbVar) {
        super(context, 14.0f, nvbVar);
        this.f = vdcVar;
    }

    @Override
    public final void a(String str) {
        pcb pcbVar = this.f.w;
        ocb ocbVar = pcbVar.T;
        int i = pcbVar.c;
        if (pcbVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(pcbVar.O, true);
            pcbVar.O = 0;
        }
        if (pcbVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(pcbVar.P, true);
            pcbVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            pcbVar.S = null;
            pcbVar.G.clear();
            pcbVar.J.clear();
            pcbVar.F.clear();
            pcbVar.e.b(false);
            pcbVar.f();
        } else {
            pcbVar.S = str.toLowerCase();
        }
        ul.r(ocbVar);
        ul.f3(ocbVar, 300L);
    }
}

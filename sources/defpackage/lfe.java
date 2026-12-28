package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class lfe implements re {
    public final byte a;
    public final nfe b;

    public lfe(nfe nfeVar, byte b) {
        this.a = b;
        this.b = nfeVar;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        nfe nfeVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nfeVar.getContext());
                String M0 = ki6.M0(2131743425, null);
                ze zeVar2 = alertDialog$Builder.a;
                zeVar2.X = M0;
                zeVar2.V = ki6.M0(2131689472, null);
                alertDialog$Builder.j(ki6.M0(2131751575, null), new lfe(nfeVar, (byte) 2));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                return;
            case 1:
                nfeVar.a();
                return;
            default:
                ze zeVar3 = new ze(3, null, nfeVar.getContext());
                zeVar3.m0 = false;
                ?? tLMethod = new TLMethod();
                tLMethod.reason = "Decline ToS update";
                ConnectionsManager.getInstance(nfeVar.e).sendRequest(tLMethod, new ata(nfeVar, zeVar3, (byte) 15));
                zeVar3.show();
                return;
        }
    }
}

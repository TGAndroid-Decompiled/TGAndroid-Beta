package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_account_deleteAccount_layer142;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class u4c implements we {
    public final byte a;
    public final w4c b;

    public u4c(w4c w4cVar, byte b) {
        this.a = b;
        this.b = w4cVar;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        w4c w4cVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w4cVar.getContext());
                String M0 = xo6.M0(2131743422, null);
                ef efVar2 = alertDialog$Builder.a;
                efVar2.X = M0;
                efVar2.V = xo6.M0(2131689472, null);
                alertDialog$Builder.j(xo6.M0(2131751575, null), new u4c(w4cVar, (byte) 2));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                return;
            case 1:
                w4cVar.a();
                return;
            default:
                ef efVar3 = new ef(3, null, w4cVar.getContext());
                efVar3.m0 = false;
                TLMethod_account_deleteAccount_layer142 tLMethod_account_deleteAccount_layer142 = new TLMethod_account_deleteAccount_layer142();
                tLMethod_account_deleteAccount_layer142.reason = "Decline ToS update";
                ConnectionsManager.getInstance(w4cVar.e).sendRequest(tLMethod_account_deleteAccount_layer142, new f4b(w4cVar, efVar3, (byte) 16));
                efVar3.show();
                return;
        }
    }
}

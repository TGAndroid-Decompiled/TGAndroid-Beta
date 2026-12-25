package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_account_deleteAccount_layer142;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class o3c implements we {
    public final byte a;
    public final q3c b;

    public o3c(q3c q3cVar, byte b) {
        this.a = b;
        this.b = q3cVar;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        q3c q3cVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(q3cVar.getContext());
                String M0 = uo6.M0(2131743425, null);
                ef efVar2 = alertDialog$Builder.a;
                efVar2.X = M0;
                efVar2.V = uo6.M0(2131689472, null);
                alertDialog$Builder.j(uo6.M0(2131751575, null), new o3c(q3cVar, (byte) 2));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                return;
            case 1:
                q3cVar.a();
                return;
            default:
                ef efVar3 = new ef(3, null, q3cVar.getContext());
                efVar3.m0 = false;
                TLMethod_account_deleteAccount_layer142 tLMethod_account_deleteAccount_layer142 = new TLMethod_account_deleteAccount_layer142();
                tLMethod_account_deleteAccount_layer142.reason = "Decline ToS update";
                ConnectionsManager.getInstance(q3cVar.e).sendRequest(tLMethod_account_deleteAccount_layer142, new g3b(q3cVar, efVar3, (byte) 15));
                efVar3.show();
                return;
        }
    }
}

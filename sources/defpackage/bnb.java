package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class bnb implements ed {
    public final byte a;
    public final dnb b;

    public bnb(dnb dnbVar, byte b) {
        this.a = b;
        this.b = dnbVar;
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        dnb dnbVar = this.b;
        switch (b) {
            case 0:
                dnbVar.a();
                return;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dnbVar.getContext());
                String M0 = sc6.M0(2131743623, null);
                hd hdVar2 = alertDialog$Builder.a;
                hdVar2.U = M0;
                hdVar2.S = sc6.M0(2131689472, null);
                alertDialog$Builder.j(sc6.M0(2131751609, null), new bnb(dnbVar, (byte) 2));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                alertDialog$Builder.o();
                return;
            default:
                hd hdVar3 = new hd(3, null, dnbVar.getContext());
                hdVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(dnbVar.d).sendRequest(deleteaccount, new tua(dnbVar, hdVar3, (byte) 12));
                hdVar3.show();
                return;
        }
    }
}

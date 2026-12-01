package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class mpb implements ed {
    public final byte a;
    public final opb b;

    public mpb(opb opbVar, byte b) {
        this.a = b;
        this.b = opbVar;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        opb opbVar = this.b;
        switch (b) {
            case 0:
                opbVar.a();
                return;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(opbVar.getContext());
                String M0 = ue6.M0(2131743623, null);
                hd hdVar2 = alertDialog$Builder.a;
                hdVar2.U = M0;
                hdVar2.S = ue6.M0(2131689472, null);
                alertDialog$Builder.j(ue6.M0(2131751609, null), new mpb(opbVar, (byte) 2));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.o();
                return;
            default:
                hd hdVar3 = new hd(3, null, opbVar.getContext());
                hdVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(opbVar.d).sendRequest(deleteaccount, new cxa(opbVar, hdVar3, (byte) 12));
                hdVar3.show();
                return;
        }
    }
}

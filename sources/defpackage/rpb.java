package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class rpb implements ed {
    public final byte a;
    public final tpb b;

    public rpb(tpb tpbVar, byte b) {
        this.a = b;
        this.b = tpbVar;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        tpb tpbVar = this.b;
        switch (b) {
            case 0:
                tpbVar.a();
                return;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tpbVar.getContext());
                String M0 = ue6.M0(2131743618, null);
                hd hdVar2 = alertDialog$Builder.a;
                hdVar2.U = M0;
                hdVar2.S = ue6.M0(2131689472, null);
                alertDialog$Builder.j(ue6.M0(2131751609, null), new rpb(tpbVar, (byte) 2));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.o();
                return;
            default:
                hd hdVar3 = new hd(3, null, tpbVar.getContext());
                hdVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(tpbVar.d).sendRequest(deleteaccount, new gxa(tpbVar, hdVar3, (byte) 12));
                hdVar3.show();
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class nnb implements fe {
    public final byte a;
    public final pnb b;

    public nnb(pnb pnbVar, byte b) {
        this.a = b;
        this.b = pnbVar;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        pnb pnbVar = this.b;
        switch (b) {
            case 0:
                pnbVar.a();
                return;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pnbVar.getContext());
                String M0 = nd6.M0(2131743599, null);
                ie ieVar2 = alertDialog$Builder.a;
                ieVar2.U = M0;
                ieVar2.S = nd6.M0(2131689472, null);
                alertDialog$Builder.j(nd6.M0(2131751585, null), new nnb(pnbVar, (byte) 2));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder.o();
                return;
            default:
                ie ieVar3 = new ie(3, null, pnbVar.getContext());
                ieVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(pnbVar.d).sendRequest(deleteaccount, new dva(pnbVar, ieVar3, (byte) 12));
                ieVar3.show();
                return;
        }
    }
}

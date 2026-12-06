package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class esb implements td {
    public final byte a;
    public final gsb b;

    public esb(gsb gsbVar, byte b) {
        this.a = b;
        this.b = gsbVar;
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        gsb gsbVar = this.b;
        switch (b) {
            case 0:
                gsbVar.a();
                return;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gsbVar.getContext());
                String M0 = fg6.M0(2131743573, null);
                wd wdVar2 = alertDialog$Builder.a;
                wdVar2.U = M0;
                wdVar2.S = fg6.M0(2131689472, null);
                alertDialog$Builder.j(fg6.M0(2131751610, null), new esb(gsbVar, (byte) 2));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.o();
                return;
            default:
                wd wdVar3 = new wd(3, null, gsbVar.getContext());
                wdVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(gsbVar.d).sendRequest(deleteaccount, new xza(gsbVar, wdVar3, (byte) 12));
                wdVar3.show();
                return;
        }
    }
}

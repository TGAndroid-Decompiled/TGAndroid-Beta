package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class atb implements vd {
    public final byte a;
    public final ctb b;

    public atb(ctb ctbVar, byte b) {
        this.a = b;
        this.b = ctbVar;
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        ctb ctbVar = this.b;
        switch (b) {
            case 0:
                ctbVar.a();
                return;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ctbVar.getContext());
                String M0 = kh6.M0(2131743564, null);
                de deVar2 = alertDialog$Builder.a;
                deVar2.U = M0;
                deVar2.S = kh6.M0(2131689472, null);
                alertDialog$Builder.j(kh6.M0(2131751610, null), new atb(ctbVar, (byte) 2));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder.o();
                return;
            default:
                de deVar3 = new de(3, null, ctbVar.getContext());
                deVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(ctbVar.d).sendRequest(deleteaccount, new u0b(ctbVar, deVar3, (byte) 12));
                deVar3.show();
                return;
        }
    }
}

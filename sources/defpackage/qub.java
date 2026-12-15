package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qub implements vd {
    public final byte a;
    public final sub b;

    public qub(sub subVar, byte b) {
        this.a = b;
        this.b = subVar;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        sub subVar = this.b;
        switch (b) {
            case 0:
                subVar.a();
                return;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(subVar.getContext());
                String M0 = hi6.M0(2131743534, null);
                de deVar2 = alertDialog$Builder.a;
                deVar2.U = M0;
                deVar2.S = hi6.M0(2131689472, null);
                alertDialog$Builder.j(hi6.M0(2131751611, null), new qub(subVar, (byte) 2));
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                alertDialog$Builder.o();
                return;
            default:
                de deVar3 = new de(3, null, subVar.getContext());
                deVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(subVar.d).sendRequest(deleteaccount, new t2b(subVar, deVar3, (byte) 11));
                deVar3.show();
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class jub implements vd {
    public final byte a;
    public final lub b;

    public jub(lub lubVar, byte b) {
        this.a = b;
        this.b = lubVar;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        lub lubVar = this.b;
        switch (b) {
            case 0:
                lubVar.a();
                return;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lubVar.getContext());
                String M0 = fi6.M0(2131743534, null);
                de deVar2 = alertDialog$Builder.a;
                deVar2.U = M0;
                deVar2.S = fi6.M0(2131689472, null);
                alertDialog$Builder.j(fi6.M0(2131751611, null), new jub(lubVar, (byte) 2));
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                alertDialog$Builder.o();
                return;
            default:
                de deVar3 = new de(3, null, lubVar.getContext());
                deVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(lubVar.d).sendRequest(deleteaccount, new q2b(lubVar, deVar3, (byte) 11));
                deVar3.show();
                return;
        }
    }
}

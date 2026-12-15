package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class sub implements vd {
    public final byte a;
    public final uub b;

    public sub(uub uubVar, byte b) {
        this.a = b;
        this.b = uubVar;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        uub uubVar = this.b;
        switch (b) {
            case 0:
                uubVar.a();
                return;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uubVar.getContext());
                String M0 = ii6.M0(2131743534, null);
                de deVar2 = alertDialog$Builder.a;
                deVar2.U = M0;
                deVar2.S = ii6.M0(2131689472, null);
                alertDialog$Builder.j(ii6.M0(2131751611, null), new sub(uubVar, (byte) 2));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                alertDialog$Builder.o();
                return;
            default:
                de deVar3 = new de(3, null, uubVar.getContext());
                deVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(uubVar.d).sendRequest(deleteaccount, new u2b(uubVar, deVar3, (byte) 11));
                deVar3.show();
                return;
        }
    }
}

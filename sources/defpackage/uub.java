package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class uub implements vd {
    public final byte a;
    public final wub b;

    public uub(wub wubVar, byte b) {
        this.a = b;
        this.b = wubVar;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        wub wubVar = this.b;
        switch (b) {
            case 0:
                wubVar.a();
                return;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wubVar.getContext());
                String M0 = ki6.M0(2131743534, null);
                de deVar2 = alertDialog$Builder.a;
                deVar2.U = M0;
                deVar2.S = ki6.M0(2131689472, null);
                alertDialog$Builder.j(ki6.M0(2131751611, null), new uub(wubVar, (byte) 2));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                alertDialog$Builder.o();
                return;
            default:
                de deVar3 = new de(3, null, wubVar.getContext());
                deVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(wubVar.d).sendRequest(deleteaccount, new w2b(wubVar, deVar3, (byte) 11));
                deVar3.show();
                return;
        }
    }
}

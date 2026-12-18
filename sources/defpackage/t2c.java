package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class t2c implements wd {
    public final byte a;
    public final v2c b;

    public t2c(v2c v2cVar, byte b) {
        this.a = b;
        this.b = v2cVar;
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        v2c v2cVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(v2cVar.getContext());
                String M0 = on6.M0(2131743498, null);
                ee eeVar2 = alertDialog$Builder.a;
                eeVar2.X = M0;
                eeVar2.V = on6.M0(2131689472, null);
                alertDialog$Builder.j(on6.M0(2131751611, null), new t2c(v2cVar, (byte) 2));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                alertDialog$Builder.o();
                return;
            case 1:
                v2cVar.a();
                return;
            default:
                ee eeVar3 = new ee(3, null, v2cVar.getContext());
                eeVar3.m0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(v2cVar.e).sendRequest(deleteaccount, new x9b(v2cVar, eeVar3, (byte) 12));
                eeVar3.show();
                return;
        }
    }
}

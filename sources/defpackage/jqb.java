package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class jqb implements md {
    public final byte a;
    public final lqb b;

    public jqb(lqb lqbVar, byte b) {
        this.a = b;
        this.b = lqbVar;
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        lqb lqbVar = this.b;
        switch (b) {
            case 0:
                lqbVar.a();
                return;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lqbVar.getContext());
                String M0 = of6.M0(2131743617, null);
                pd pdVar2 = alertDialog$Builder.a;
                pdVar2.U = M0;
                pdVar2.S = of6.M0(2131689472, null);
                alertDialog$Builder.j(of6.M0(2131751609, null), new jqb(lqbVar, (byte) 2));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                alertDialog$Builder.o();
                return;
            default:
                pd pdVar3 = new pd(3, null, lqbVar.getContext());
                pdVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(lqbVar.d).sendRequest(deleteaccount, new yxa(lqbVar, pdVar3, (byte) 12));
                pdVar3.show();
                return;
        }
    }
}
